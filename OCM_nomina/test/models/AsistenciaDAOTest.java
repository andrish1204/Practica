package models;

import java.sql.ResultSet;
import javax.swing.JTable;
import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.table.TableModel;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Dell
 */
public class AsistenciaDAOTest {
    
    public AsistenciaDAOTest() {
    }

    /**
     * Test of insertarAsistencia method, of class AsistenciaDAO.
     */
    @Test
    public void testInsertarAsistencia() {
        // Datos de prueba
        int idEmpleadoPrueba = 1;  // Cambia al ID de un empleado existente para la prueba
        int horasTrabajadasPrueba = 8;
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");

        // Ejecutar el método de inserción
        AsistenciaDAO.insertarAsistencia(idEmpleadoPrueba, horasTrabajadasPrueba, conexion);

        // Verificar que el registro fue insertado
        try (Connection conn = conexion.establecerConexion()) {
            String query = "SELECT * FROM asistencia WHERE id_empleado = ? AND horas_trabajadas = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, idEmpleadoPrueba);
            stmt.setInt(2, horasTrabajadasPrueba);
            ResultSet rs = stmt.executeQuery();

            // Verifica que el registro existe
            assertTrue(rs.next());
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conexion.cerrarConexion();
        }
    }

    /**
     * Test of modificarAsistencia method, of class AsistenciaDAO.
     */
    @Test
    public void testModificarAsistencia() {
        // Datos iniciales de prueba
        int idAsistenciaPrueba = 45;       // Cambia este valor al ID de un registro existente
        int nuevoIdEmpleado = 2;          // Cambia a un ID de empleado válido
        int nuevasHorasTrabajadas = 6;
        String nuevaFecha = "2024-10-31 00:00:00";
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");

        // Ejecutar el método de modificación
        AsistenciaDAO.modificarAsistencia(idAsistenciaPrueba, nuevoIdEmpleado, nuevasHorasTrabajadas,
                nuevaFecha, conexion);

        // Verificar que el registro fue modificado correctamente
        try (Connection conn = conexion.establecerConexion()) {
            String query = "SELECT * FROM asistencia WHERE id_asistencia = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, idAsistenciaPrueba);
            ResultSet rs = stmt.executeQuery();

            // Verificar que el registro modificado tiene los nuevos valores
            assertTrue(rs.next());
            assertEquals(nuevoIdEmpleado, rs.getInt("id_empleado"));
            assertEquals(nuevasHorasTrabajadas, rs.getInt("horas_trabajadas"));
            assertEquals(nuevaFecha, rs.getString("fecha"));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conexion.cerrarConexion();
        }
    }

    /**
     * Test of eliminarAsistencia method, of class AsistenciaDAO.
     */
    @Test
    public void testEliminarAsistencia() {
        // Datos iniciales de prueba
        int idAsistenciaPrueba = 45;  // Cambia este valor al ID de un registro existente
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");

        // Ejecutar el método de eliminación
        AsistenciaDAO.eliminarAsistencia(conexion, idAsistenciaPrueba);

        // Verificar que el registro fue eliminado correctamente
        try (Connection conn = conexion.establecerConexion()) {
            String query = "SELECT * FROM asistencia WHERE id_asistencia = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, idAsistenciaPrueba);
            ResultSet rs = stmt.executeQuery();

            // Asegurarse de que no se encontró el registro eliminado
            assertFalse(rs.next());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conexion.cerrarConexion();
        }
    }
    
}
