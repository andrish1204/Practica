
package models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Dell
 */
public class NominaDAO {
    
    public static ResultSet ListarTabla(String consulta, ConexionMysql conexion){
        Connection cn = conexion.establecerConexion();
        Statement sql;
        ResultSet datos = null;
        
        try{
            sql = cn.createStatement();
            datos = sql.executeQuery(consulta);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"Error al tratar de listar los registros "+e.toString());
        }
        return datos;
    }
    
    public static void consultaMensual(JTable tabla, ConexionMysql conexion, String anio, String mes){
        DefaultTableModel md = new DefaultTableModel();
        ResultSet rs = NominaDAO.ListarTabla("SELECT \n"
                + "    n.id_nomina,\n"
                + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                + "    p.nombre AS Puesto,\n"
                + "    n.total_prestaciones AS Prestaciones,\n"
                + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                + "    n.fecha AS Fecha,\n"
                + "    n.total_neto AS Total_Neto\n"
                + "FROM \n"
                + "    nomina n\n"
                + "JOIN \n"
                + "    empleado e ON n.id_empleado = e.id_empleado\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto\n"
                + "WHERE \n"
                + "    YEAR(n.fecha) = "+anio+" AND MONTH(n.fecha) = "+mes+" -- Cambia el número 3 por el mes deseado\n"
                + "ORDER BY \n"
                + "    e.apellido1 ASC;  -- Ordena por ID de empleado o cualquier otro criterio", conexion);
                md.setColumnIdentifiers(new Object[]{
                    "ID Nómina",
                    "Nombre",
                    "Puesto",
                    "Prestaciones",
                    "Horas trabajadas",
                    "Fecha",
                    "Total neto"});

                try {
                    while (rs.next()) {
                        md.addRow(new Object[]{
                            rs.getInt("id_nomina"),
                            rs.getString("Nombre"),
                            rs.getString("Puesto"),
                            rs.getFloat("Prestaciones"),
                            rs.getInt("Horas_Trabajadas"),                            
                            rs.getTimestamp("Fecha"),
                            rs.getInt("Total_Neto")
                        });
                        tabla.setModel(md);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,"Error al hacer la consulta: "+e.toString());
                }
    }
    
    public static void consultaAnual(JTable tabla, ConexionMysql conexion, String anio){
        DefaultTableModel md = new DefaultTableModel();
        ResultSet rs = NominaDAO.ListarTabla("SELECT \n"
                + "    n.id_nomina,\n"
                + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                + "    p.nombre AS Puesto,\n"
                + "    n.total_prestaciones AS Prestaciones,\n"
                + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                + "    n.fecha AS Fecha,\n"
                + "    n.total_neto AS Total_Neto\n"
                + "FROM \n"
                + "    nomina n\n"
                + "JOIN \n"
                + "    empleado e ON n.id_empleado = e.id_empleado\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto\n"
                + "WHERE \n"
                + "    YEAR(n.fecha) = "+anio+";", conexion);
                md.setColumnIdentifiers(new Object[]{
                    "ID Nómina",
                    "Nombre",
                    "Puesto",
                    "Prestaciones",
                    "Horas trabajadas",
                    "Fecha",
                    "Total neto"});

                try {
                    while (rs.next()) {
                        md.addRow(new Object[]{
                            rs.getInt("id_nomina"),
                            rs.getString("Nombre"),
                            rs.getString("Puesto"),
                            rs.getFloat("Prestaciones"),
                            rs.getInt("Horas_Trabajadas"),                           
                            rs.getTimestamp("Fecha"),
                            rs.getInt("Total_Neto")
                        });
                        tabla.setModel(md);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,"Error al hacer la consulta: "+e.toString());
                }
    }
    
    public static void consultaPorDepartamento(JTable tabla, ConexionMysql conexion,String anio, String mes, String departamento){
        DefaultTableModel md = new DefaultTableModel();
        ResultSet rs = NominaDAO.ListarTabla("SELECT \n"
                + "    n.id_nomina,\n"
                + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                + "    p.nombre AS Puesto,\n"
                + "    n.total_prestaciones AS Prestaciones,\n"
                + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                + "    n.fecha AS Fecha,\n"
                + "    n.total_neto AS Total_Neto\n"
                + "FROM \n"
                + "    nomina n\n"
                + "JOIN \n"
                + "    empleado e ON n.id_empleado = e.id_empleado\n"
                + "JOIN \n"
                + "    puesto p ON e.puesto = p.id_puesto\n"
                + "JOIN \n"
                + "    departamento d ON p.id_departamento = d.id_departamento -- Relacionar con departamento\n"
                + "WHERE \n"
                + "    YEAR(n.fecha) = "+anio+" \n"
                + "    AND MONTH(n.fecha) = "+mes+"  -- Cambia el número 3 por el mes deseado\n"
                + "    AND d.id_departamento = "+departamento+" -- Cambia el 1 por el ID del departamento deseado\n"
                + "ORDER BY \n"
                + "    e.id_empleado;  -- Ordena por ID de empleado o cualquier otro criterio", conexion);
                md.setColumnIdentifiers(new Object[]{
                    "ID Nómina",
                    "Nombre",
                    "Puesto",
                    "Prestaciones",
                    "Horas trabajadas",
                    "Fecha",
                    "Total neto"});

                try {
                    while (rs.next()) {
                        md.addRow(new Object[]{
                            rs.getInt("id_nomina"),
                            rs.getString("Nombre"),
                            rs.getString("Puesto"),
                            rs.getFloat("Prestaciones"),
                            rs.getInt("Horas_Trabajadas"),
                            rs.getTimestamp("Fecha"),
                            rs.getInt("Total_Neto")
                        });
                        tabla.setModel(md);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,"Error al hacer la consulta: "+e.toString());
                }
    }
    
    public static void actualizarNomina(int idNomina, int idEmpleado, float totalPrestaciones, int totalHorasTrabajadas, float totalNeto, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión a la base de datos
            conn = conexion.establecerConexion();

            // Preparar la consulta SQL para la actualización
            String sql = "UPDATE nomina SET id_empleado = ?, total_prestaciones = ?, total_horas_trabajadas = ?, total_neto = ? WHERE id_nomina = ?";

            // Crear el PreparedStatement con la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar valores a los placeholders
            stmt.setInt(1, idEmpleado);
            stmt.setFloat(2, totalPrestaciones);
            stmt.setInt(3, totalHorasTrabajadas);
            stmt.setFloat(4, totalNeto);
            stmt.setInt(5, idNomina);

            // Ejecutar la actualización
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null,"Modificación a la nómina exitosa");
            } else {
                JOptionPane.showMessageDialog(null,"No se pudo");
            }

            // Cerrar la conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error al hacer la consulta: "+e.toString());
        }
    }

    public static void insertarNomina(int idEmpleado, float totalPrestaciones, int totalHorasTrabajadas, float totalNeto, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión a la base de datos
            conn = conexion.establecerConexion();

            // Preparar la consulta SQL de inserción
            String sql = "INSERT INTO nomina (id_empleado, total_horas_trabajadas, total_prestaciones, total_neto)\n"
                    + "VALUES (?, ?, ?, ?);";

            // Crear el PreparedStatement con la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar valores a los placeholders
            stmt.setInt(1, idEmpleado);
            stmt.setInt(2,totalHorasTrabajadas);
            stmt.setFloat(3, totalPrestaciones);
            stmt.setFloat(4, totalNeto);

            // Ejecutar la inserción
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null,"Se añadió la nómina");
            } else {
                JOptionPane.showMessageDialog(null,"No se pudo");
            }

            // Cerrar la conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error al tratar de añadir la nómina: "+e.toString());
        }
    }

    public static void eliminarNomina(int idNomina, ConexionMysql conexion) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // Establecer conexión a la base de datos
            conn = conexion.establecerConexion();

            // Preparar la consulta SQL para eliminar el registro
            String sql = "DELETE FROM nomina WHERE id_nomina = ?";

            // Crear el PreparedStatement con la consulta
            stmt = conn.prepareStatement(sql);

            // Asignar valor al placeholder
            stmt.setInt(1, idNomina);

            // Ejecutar la eliminación
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null,"Se borro la nómina");
            } else {
                JOptionPane.showMessageDialog(null,"No se pudo");
            }

            // Cerrar la conexión
            conexion.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error al tratar de borrar la nómina: "+e.toString());
        }
    }

}
