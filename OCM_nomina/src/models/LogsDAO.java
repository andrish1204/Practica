package models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;

/**
 *
 * @author Dell
 */
public class LogsDAO {
    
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
    
    public static void consultarLogAsistencia(JTable tabla, ConexionMysql conexion){
        String[] columnNames = {
            "ID Log", "ID Empleado", "Nombre Empleado", "Accion", "Asistencia", "Usuario que realizó la acción", "Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminacion_asistencia;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_empleado"),
                    rs.getString("nombre_empleado"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha_asistencia"),
                    rs.getString("usuario"),
                    rs.getTimestamp("fecha")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void consultarLogDepartamento(JTable tabla, ConexionMysql conexion){
        String[] columnNames = {
            "ID Log", "ID Departamento", "Departamento", "Accion", "Momento de la acción", "Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminacion_departamento;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_departamento"),
                    rs.getString("nombre_departamento"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha"),
                    rs.getString("usuario")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void consultaLogEmpleado(JTable tabla, ConexionMysql conexion) {
        String[] columnNames = {
            "ID Log", "ID Empleado", "Nombre Empleado", "Accion", "Momento de la acción", "Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminaciones_empleado;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_empleado"),
                    rs.getString("nombre_empleado"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha"),
                    rs.getString("usuario")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }

    public static void consultarLogNomina(JTable tabla, ConexionMysql conexion){
        String[] columnNames = {
            "ID Log", "ID Nómina", "ID Empleado", "Horas trabajadas", "Total NETO", "Acción", "Fecha que se realizó la acción","Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminaciones_nomina;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_nomina"),
                    rs.getInt("id_empleado"),
                    rs.getInt("total_horas_trabajadas"),
                    rs.getFloat("total_neto"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha"),
                    rs.getString("usuario")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void consultarLogPrestacion(JTable tabla, ConexionMysql conexion){
        String[] columnNames = {
            "ID Log", "ID Prestación", "Prestación", "Monto de la prestación", "Acción", "Fecha que se realizó la acción","Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminaciones_prestacion;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_prestacion"),
                    rs.getString("tipo_prestacion"),
                    rs.getFloat("monto"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha"),
                    rs.getString("usuario")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void consultarLogPuesto(JTable tabla, ConexionMysql conexion){
        String[] columnNames = {
            "ID Log", "ID Puesto", "Puesto", "Descripción", "Acción", "Fecha que se realizó la acción", "Usuario que realizó la acción"};

        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);
        ResultSet rs = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.log_eliminaciones_puesto;", conexion);

        try {
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_log"),
                    rs.getInt("id_puesto"),
                    rs.getString("nombre_puesto"),
                    rs.getString("descripcion"),
                    rs.getString("accion"),
                    rs.getTimestamp("fecha"),
                    rs.getString("usuario")
                });
                tabla.setModel(md);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    
}
