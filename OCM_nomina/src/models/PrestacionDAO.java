package models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTable;

/**
 *
 * @author Dell
 */
public class PrestacionDAO {
    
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
    
    public static void consultarPrestaciones(JTable tabla, ConexionMysql conexion) {
        // Definir los nombres de las columnas que se mostrarán en la tabla
        String[] columnNames = {
            "ID Prestación", "Prestacion", "Monto Prestación", "Descripcion"
        };

        // Crear el modelo de tabla personalizado con los nombres de columna definidos
        TablaPersonalizada md = new TablaPersonalizada(null, columnNames);

        // Ejecutar la consulta para obtener los datos de la tabla Prestacion
        ResultSet rs = PrestacionDAO.ListarTabla("SELECT id_prestacion, tipo_prestacion, monto, descripcion FROM Prestacion;", conexion);

        try {
            // Iterar sobre los resultados y agregar cada fila al modelo de tabla
            while (rs.next()) {
                md.addRow(new Object[]{
                    rs.getInt("id_prestacion"),
                    rs.getString("tipo_prestacion"),
                    rs.getDouble("monto"),
                    rs.getString("descripcion")
                });
            }

            // Asignar el modelo a la tabla
            tabla.setModel(md);

        } catch (Exception e) {
            // Mostrar un mensaje de error en caso de excepción
            JOptionPane.showMessageDialog(null, "Error al hacer la consulta: " + e.toString());
        }
    }
    
    public static void insertarPrestacion(String tipoPrestacion, double monto, String descripcion, ConexionMysql conexion) {
        String query = "INSERT INTO prestacion (tipo_prestacion, monto, descripcion) VALUES (?, ?, ?);";
        try {
            PreparedStatement stmt = conexion.establecerConexion().prepareStatement(query);
            stmt.setString(1, tipoPrestacion);  // Establece el tipo de prestación
            stmt.setDouble(2, monto);           // Establece el monto de la prestación
            stmt.setString(3, descripcion);     // Establece la descripción de la prestación
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Prestación insertada correctamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al insertar la prestación: " + e.toString());
        }
    }
    
    public static void actualizarPrestacion(int idPrestacion, String tipoPrestacion, float monto, String descripcion, ConexionMysql conexion) {
        String query = "UPDATE prestacion SET tipo_prestacion = ?, monto = ?, descripcion = ? WHERE id_prestacion = ?;";

        try {
            PreparedStatement stmt = conexion.establecerConexion().prepareStatement(query);
            stmt.setString(1, tipoPrestacion);   // Establece el nuevo tipo de prestación
            stmt.setFloat(2, monto);            // Establece el nuevo monto de la prestación
            stmt.setString(3, descripcion);      // Establece la nueva descripción de la prestación
            stmt.setInt(4, idPrestacion);        // Establece el ID de la prestación a modificar

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Prestación actualizada correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ninguna prestación con el ID especificado.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la prestación: " + e.toString());
        }
    }

    public static void eliminarPrestacion(int idPrestacion, ConexionMysql conexion) {
        String query = "DELETE FROM prestacion WHERE id_prestacion = ?;";
        try {
            PreparedStatement stmt = conexion.establecerConexion().prepareStatement(query);
            stmt.setInt(1, idPrestacion);  // Establece el ID de la prestación a eliminar

            int rowsDeleted = stmt.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Prestación eliminada correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ninguna prestación con el ID especificado.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar la prestación: " + e.toString());
        }
    }


}
