package models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTable;

/**
 *
 * @author Chico
 */
public class EmpleadoDAO {

    public static ResultSet ListarTabla(String consulta, ConexionMysql conexion) {
        Connection cn = conexion.establecerConexion();
        Statement sql;
        ResultSet datos = null;

        try {
            sql = cn.createStatement();
            datos = sql.executeQuery(consulta);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al tratar de listar los registros " + e.toString());
        }
        return datos;
    }

    public static void consultaEmpleado(JTable tabla, ConexionMysql conexion) {
        String[] columnNames = {
            "ID",
            "Nombre",
            "Primer apellido",
            "Segundo apellido",
            "Departamento",
            "Puesto",
            "Fecha de ingreso",
            "Activo"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT \n"
                + "    e.id_empleado AS ID,\n"
                + "    e.nombre AS Nombre,\n"
                + "    e.apellido1 AS Primer_apellido,\n"
                + "    e.apellido2 AS Segundo_apellido,\n"
                + "    d.nombre AS Departamento,  -- Se obtiene el nombre del departamento\n"
                + "    p.nombre AS Puesto,         -- Se obtiene el nombre del puesto\n"
                + "    e.fecha_ingreso AS Fecha_ingreso,\n"
                + "    e.activo AS Activo\n"
                + "FROM \n"
                + "    empleado e\n"
                + "JOIN \n"
                + "    departamento d ON e.id_departamento = d.id_departamento  -- Relación con la tabla departamento\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto                      -- Relación con la tabla puesto\n"
                + "ORDER BY \n"
                + "    e.apellido1 ASC;  -- Ordenar por primer apellido (puedes modificarlo si lo necesitas)", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("ID"),
                    rs.getString("Nombre"),
                    rs.getString("Primer_apellido"),
                    rs.getString("Segundo_apellido"),
                    rs.getString("Departamento"),
                    rs.getString("Puesto"),
                    rs.getTimestamp("Fecha_ingreso"),
                    rs.getInt("Activo")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }

    public static void consultaEmpleadoFiltro(JTable tabla, ConexionMysql conexion, String departamento,
            String mes, String anio) {
        String[] columnNames = {
            "ID",
            "Nombre",
            "Primer apellido",
            "Segundo apellido",
            "Departamento",
            "Puesto",
            "Fecha de ingreso",
            "Activo"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT \n"
                + "    e.id_empleado AS ID,\n"
                + "    e.nombre AS Nombre,\n"
                + "    e.apellido1 AS Primer_apellido,\n"
                + "    e.apellido2 AS Segundo_apellido,\n"
                + "    d.nombre AS Departamento,   -- Se obtiene el nombre del departamento\n"
                + "    p.nombre AS Puesto,         -- Se obtiene el nombre del puesto\n"
                + "    e.fecha_ingreso AS Fecha_ingreso,\n"
                + "    e.activo AS Activo\n"
                + "FROM \n"
                + "    empleado e\n"
                + "JOIN \n"
                + "    departamento d ON e.id_departamento = d.id_departamento  -- Relación con la tabla departamento\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto                       -- Relación con la tabla puesto\n"
                + "WHERE \n"
                + "    MONTH(e.fecha_ingreso) = "+mes+" AND YEAR(e.fecha_ingreso) = "+anio+" AND d.nombre = \""+departamento+"\" -- Filtrar por mes y año\n"
                + "ORDER BY \n"
                + "    e.apellido1 ASC;", conexion);
        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("ID"),
                    rs.getString("Nombre"),
                    rs.getString("Primer_apellido"),
                    rs.getString("Segundo_apellido"),
                    rs.getString("Departamento"),
                    rs.getString("Puesto"),
                    rs.getTimestamp("Fecha_ingreso"),
                    rs.getInt("Activo")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void insertarEmpleado(int puesto, String nombre, String apellido1, String apellido2, int idDepartamento, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión
            conn = conexion.establecerConexion();

            // Crear la consulta SQL
            String sql = "INSERT INTO empleado (puesto, nombre, apellido1, apellido2, id_departamento) "
                    + "VALUES (?, ?, ?, ?, ?)";

            // Preparar la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar los valores a los placeholders
            stmt.setInt(1, puesto);
            stmt.setString(2, nombre);
            stmt.setString(3, apellido1);
            stmt.setString(4, apellido2);
            stmt.setInt(5, idDepartamento);

            // Ejecutar la consulta
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Empleado insertado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al insertar el empleado.");
            }

            // Cerrar conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al insertar el empleado: " + e.toString());
        }
    }

    public static void eliminarEmpleado(ConexionMysql conexion, int idEmpleado) {
        String query = "DELETE FROM empleado WHERE id_empleado = ?";
        Connection conn = null;

        try {
            conn = conexion.establecerConexion();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, idEmpleado);  // Establecemos el valor del id_empleado en el query

            int filasAfectadas = ps.executeUpdate();  // Ejecutamos el DELETE
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Empleado con ID " + idEmpleado + " eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un empleado con ID " + idEmpleado + ".");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el empleado: " + e.getMessage());
        }
    }

    public static void actualizarEmpleado(int idEmpleado, String nuevoNombre, String nuevoApellido1, String nuevoApellido2,
            int nuevoIdDepartamento, int nuevoPuesto, boolean nuevoActivo, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión a la base de datos
            conn = conexion.establecerConexion();

            // Preparar la consulta SQL para actualizar todos los campos
            String sql = "UPDATE empleado SET nombre = ?, apellido1 = ?, apellido2 = ?, "
                    + "id_departamento = ?, puesto = ?, activo = ? WHERE id_empleado = ?";

            // Crear el PreparedStatement con la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar valores a los placeholders
            stmt.setString(1, nuevoNombre);
            stmt.setString(2, nuevoApellido1);
            stmt.setString(3, nuevoApellido2);
            stmt.setInt(4, nuevoIdDepartamento);  // Se asume que id_departamento es un int
            stmt.setInt(5, nuevoPuesto);          // Se asume que puesto es un int (id del puesto)
            stmt.setBoolean(6, nuevoActivo);      // Se asume que activo es booleano
            stmt.setInt(7, idEmpleado);           // El id del empleado que se va a modificar

            // Ejecutar la actualización
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Registro de empleado actualizado correctamente.");
            } else {
                System.out.println("No se encontró ningún empleado con ese ID.");
            }

            // Cerrar la conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int convertirIdDepartamento(String departamento) {
        switch (departamento) {
            case "Recursos humanos":
                return 1;

            case "Ventas":
                return 2;

            case "Tecnología":
                return 3;

            case "Finanzas":
                return 4;

            case "Producción":
                return 5;

            case "Logística":
                return 6;

            case "Marketing":
                return 7;

            case "Compras":
                return 8;

            case "Atención al cliente":
                return 9;

            case "Legal":
                return 10;
        }
        return -1;
    }

    public static int convertirIdPuesto(String puesto) {
        switch (puesto) {
            case "Gerente de Ventas":
                return 2;

            case "Desarrollador de Software":
                return 3;

            case "Contador":
                return 4;

            case "Supervisor de Producción":
                return 5;

            case "Coordinador de Logística":
                return 6;

            case "Especialista en Marketing Digital":
                return 7;

            case "Comprador":
                return 8;

            case "Asesor de Atencion al Cliente":
                return 9;

            case "Abogado Corporativo":
                return 10;

            case "Especialista en Reclutamiento":
                return 11;
        }
        return -1;
    }
}
