package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;

/**
 *
 * @author Dell
 */
public class AsistenciaDAO {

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

    public static void consultaAsistenciaFiltro(JTable tabla, ConexionMysql conexion, String departamento,
            String mes, String anio) {
        String[] columnNames = {
            "ID Asistencia",
            "ID Empleado",
            "Nombre del empleado",
            "Departamento",
            "Puesto",
            "Horas trabajadas",
            "Fecha de toma de asistencia"
        };

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT \n"
                + "    a.id_asistencia AS \"ID Asistencia\",\n"
                + "    a.id_empleado AS \"ID Empleado\",\n"
                + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS \"Nombre del Empleado\",\n"
                + "    d.nombre AS \"Departamento\",\n"
                + "    p.nombre AS \"Puesto\",\n"
                + "    a.horas_trabajadas AS \"Horas Trabajadas\",\n"
                + "    a.fecha AS \"Fecha toma de asistencia\"\n"
                + "FROM \n"
                + "    asistencia a\n"
                + "JOIN \n"
                + "    empleado e ON a.id_empleado = e.id_empleado\n"
                + "JOIN \n"
                + "    departamento d ON e.id_departamento = d.id_departamento\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto\n"
                + "WHERE \n"
                + "    MONTH(a.fecha) = "+mes+" AND YEAR(a.fecha) = "+anio+" AND d.nombre = \""+departamento+"\"\n"
                + "ORDER BY \n"
                + "    e.apellido1 ASC;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("ID Asistencia"),
                    rs.getInt("ID Empleado"),
                    rs.getString("Nombre del Empleado"),
                    rs.getString("Departamento"),
                    rs.getString("Puesto"),
                    rs.getInt("Horas Trabajadas"),
                    rs.getTimestamp("Fecha toma de asistencia")

                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void insertarAsistencia(int id_empleado, int horas_trabajadas, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión
            conn = conexion.establecerConexion();

            // Crear la consulta SQL
            String sql = "INSERT INTO asistencia (id_empleado, horas_trabajadas) "
                    + "VALUES (?, ?);";

            // Preparar la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar los valores a los placeholders
            stmt.setInt(1, id_empleado);
            stmt.setInt(2, horas_trabajadas);

            // Ejecutar la consulta
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Asistencia insertado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al insertar la asistencia.");
            }

            // Cerrar conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al insertar el empleado: " + e.toString());
        }
    }
    
    public static void modificarAsistencia(int idAsistencia, int idEmpleado, int horasTrabajadas, String fecha, ConexionMysql conexion) {
        String sql = "UPDATE asistencia SET  id_empleado = ?, horas_trabajadas = ?, fecha = ? WHERE id_asistencia = ?";

        try (Connection con = conexion.establecerConexion(); PreparedStatement pst = con.prepareStatement(sql)) {

            // Asignar valores a los parámetros de la consulta
            pst.setInt(1,idEmpleado);       // ID del empleado
            pst.setInt(2, horasTrabajadas); // Horas trabajadas
            pst.setString(3, fecha);        // Fecha en formato "YYYY-MM-DD"
            pst.setInt(4, idAsistencia);    // ID de asistencia a modificar

            // Ejecutar la modificación y verificar el resultado
            int filasAfectadas = pst.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Asistencia con ID " + idAsistencia + " modificado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la asistencia con ID " + idAsistencia + ".");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la asistencia: " + e.getMessage());
        }
    }
  
    public static void eliminarAsistencia(ConexionMysql conexion, int id_asistencia) {
        String query = "DELETE FROM asistencia WHERE id_asistencia = ?";
        Connection conn = null;

        try {
            conn = conexion.establecerConexion();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id_asistencia);  // Establecemos el valor del id_empleado en el query

            int filasAfectadas = ps.executeUpdate();  // Ejecutamos el DELETE
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Asistencia con ID " + id_asistencia + " eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la asistencia con ID " + id_asistencia + ".");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el empleado: " + e.getMessage());
        }
    }
}
