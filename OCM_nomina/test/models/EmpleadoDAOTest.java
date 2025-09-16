
package models;

import java.sql.ResultSet;
import javax.swing.JTable;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import org.junit.Test;

/**
 *
 * @author Dell
 */
public class EmpleadoDAOTest {

    /**
     * Test of ListarTabla method, of class EmpleadoDAO.
     */
    @Test
    public void testListarTabla() throws SQLException {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Ejecutar el método con una consulta válida
        ResultSet result = EmpleadoDAO.ListarTabla("SELECT * FROM ocm_nomina.empleado;", conexion);
        // Verificar que no sea nulo
        assertNotNull(result);
        // Verificar si hay datos
        assertTrue(result.next());  // Esto asegura que el ResultSet tiene al menos un registro
    }

    /**
     * Test of consultaEmpleado method, of class EmpleadoDAO.
     */
    @Test
    public void testConsultaEmpleado() throws SQLException {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");

        // Crear una JTable vacía
        JTable tabla = new JTable();
        EmpleadoDAO.consultaEmpleado(tabla, conexion);

        // Verificar que la tabla contiene los datos correctos
        assertNotNull(tabla.getModel());  // Verificar que el modelo de la tabla no es nulo
        assertTrue(tabla.getRowCount() > 0);  // Verificar que hay al menos una fila en la tabla

        // Verificaciones adicionales para las columnas y valores
        assertEquals("ID", tabla.getColumnName(0));  // Verificar que la primera columna es "ID"
        assertEquals("Nombre", tabla.getColumnName(1));  // Verificar que la segunda columna es "Nombre"

        // Si conoces los datos que deben estar en la base de datos, puedes hacer más verificaciones:
        if (tabla.getRowCount() > 0) {
            assertEquals("Maria", tabla.getValueAt(0, 1));
        }
    }
    
    /**
     * Test of consultaEmpleado method, of class EmpleadoDAO.
     */
    @Test
    public void testInsertarEmpleado() throws SQLException {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Datos de prueba para insertar un nuevo empleado
        int puesto = 2;
        String nombre = "Carlos";
        String apellido1 = "Gomez";
        String apellido2 = "Lopez";
        int idDepartamento = 2;

        // Ejecutar el método que inserta el empleado
        EmpleadoDAO.insertarEmpleado(puesto, nombre, apellido1, apellido2, idDepartamento, conexion);

        // Verificar si el empleado fue insertado correctamente consultando la base de datos
        Connection conn = conexion.establecerConexion();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM empleado WHERE nombre = ? "
                + "AND apellido1 = ? AND apellido2 = ?");
        stmt.setString(1, nombre);
        stmt.setString(2, apellido1);
        stmt.setString(3, apellido2);
        ResultSet rs = stmt.executeQuery();

        // Verificar que la consulta retorna al menos un resultado
        assertTrue(rs.next());  // Verificar que el empleado fue encontrado

        // Verificar que los datos insertados coinciden con los esperados
        assertEquals(puesto, rs.getInt("puesto"));
        assertEquals(idDepartamento, rs.getInt("id_departamento"));

        // Cerrar conexión
        conexion.cerrarConexion();
    }

    @Test
    public void testEliminarEmpleado() throws SQLException {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Insertar un empleado de prueba antes de eliminar
        Connection conn = conexion.establecerConexion();
        String insertSQL = "INSERT INTO empleado (puesto, nombre, apellido1, apellido2, id_departamento)"
                + " VALUES (?, ?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS);

        insertStmt.setInt(1, 2); // puesto
        insertStmt.setString(2, "Prueba");
        insertStmt.setString(3, "Empleado");
        insertStmt.setString(4, "Eliminar");
        insertStmt.setInt(5, 2); // id_departamento

        // Ejecutar la inserción
        insertStmt.executeUpdate();

        // Obtener el id del empleado recién insertado
        ResultSet rs = insertStmt.getGeneratedKeys();
        int idEmpleado = 0;
        if (rs.next()) {
            idEmpleado = rs.getInt(1);  // Obtener el id generado automáticamente
        }

        // Verificar que el empleado fue insertado
        assertTrue(idEmpleado > 0);  // Asegurarse de que el empleado se insertó correctamente

        // Ejecutar el método que queremos probar: eliminarEmpleado
        EmpleadoDAO.eliminarEmpleado(conexion, idEmpleado);

        // Verificar que el empleado fue eliminado correctamente
        String selectSQL = "SELECT * FROM empleado WHERE id_empleado = ?";
        PreparedStatement selectStmt = conn.prepareStatement(selectSQL);
        selectStmt.setInt(1, idEmpleado);

        ResultSet rsSelect = selectStmt.executeQuery();
        assertFalse(rsSelect.next());  // El empleado no debería existir más en la base de datos

        // Cerrar conexión
        conexion.cerrarConexion();
    }

    @Test
    public void testActualizarEmpleado() throws SQLException {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Insertar un empleado de prueba antes de actualizar
        Connection conn = conexion.establecerConexion();
        String insertSQL = "INSERT INTO empleado (puesto, nombre, apellido1, apellido2, "
                + "id_departamento, activo) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS);

        insertStmt.setInt(1, 2); // puesto (id del puesto)
        insertStmt.setString(2, "Prueba");
        insertStmt.setString(3, "Empleado");
        insertStmt.setString(4, "Actualizar");
        insertStmt.setInt(5, 2); // id_departamento
        insertStmt.setBoolean(6, true); // activo

        // Ejecutar la inserción
        insertStmt.executeUpdate();

        // Obtener el id del empleado recién insertado
        ResultSet rs = insertStmt.getGeneratedKeys();
        int idEmpleado = 0;
        if (rs.next()) {
            idEmpleado = rs.getInt(1);  // Obtener el id generado automáticamente
        }

        // Verificar que el empleado fue insertado correctamente
        assertTrue(idEmpleado > 0);

        // Ejecutar el método que queremos probar: actualizarEmpleado
        EmpleadoDAO.actualizarEmpleado(idEmpleado, "NuevoNombre", "NuevoApellido1", "NuevoApellido2",
                3, 3, false, conexion);

        // Verificar que el empleado fue actualizado correctamente
        String selectSQL = "SELECT * FROM empleado WHERE id_empleado = ?";
        PreparedStatement selectStmt = conn.prepareStatement(selectSQL);
        selectStmt.setInt(1, idEmpleado);

        ResultSet rsSelect = selectStmt.executeQuery();
        if (rsSelect.next()) {
            // Verificar que los valores fueron actualizados correctamente
            assertEquals("NuevoNombre", rsSelect.getString("nombre"));
            assertEquals("NuevoApellido1", rsSelect.getString("apellido1"));
            assertEquals("NuevoApellido2", rsSelect.getString("apellido2"));
            assertEquals(3, rsSelect.getInt("id_departamento"));  // Departamento actualizado
            assertEquals(3, rsSelect.getInt("puesto"));            // Puesto actualizado
            assertFalse(rsSelect.getBoolean("activo"));            // Activo actualizado a false
        } else {
            fail("No se encontró el empleado actualizado en la base de datos.");
        }
        // Cerrar la conexión
        conexion.cerrarConexion();
    }

}
