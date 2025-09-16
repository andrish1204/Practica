
package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Dell
 */
public class ConexionMysqlTest {
    
    public ConexionMysqlTest() {
    }

    /**
     * Test of establecerConexion method, of class ConexionMysql.
     */
    @Test
    public void testEstablecerConexion() {
        System.out.println("establecerConexion");
        ConexionMysql instance = new ConexionMysql();
        instance.setUsuario("root");
        instance.setContrasenia("qwerty124");
        Connection expResult = instance.getConectar();
        Connection result = instance.establecerConexion();
        assertEquals(expResult, result);
    }

    /**
     * Test of cerrarConexion method, of class ConexionMysql.
     */
    @Test
    public void testCerrarConexion() {
        System.out.println("cerrarConexion");
        ConexionMysql instance = new ConexionMysql();
        instance.cerrarConexion();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getConectar method, of class ConexionMysql.
     */
    @Test
    public void testGetConectar() {
        System.out.println("getConectar");
        ConexionMysql instance = new ConexionMysql();
        Connection expResult = null;
        Connection result = instance.getConectar();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getUsuario method, of class ConexionMysql.
     */
    @Test
    public void testGetUsuario() {
        System.out.println("getUsuario");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "";
        String result = instance.getUsuario();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getContrasenia method, of class ConexionMysql.
     */
    @Test
    public void testGetContrasenia() {
        System.out.println("getContrasenia");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "";
        String result = instance.getContrasenia();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of getBd method, of class ConexionMysql.
     */
    @Test
    public void testGetBd() {
        System.out.println("getBd");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "OCM_nomina";
        String result = instance.getBd();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of getIp method, of class ConexionMysql.
     */
    @Test
    public void testGetIp() {
        System.out.println("getIp");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "localhost";
        String result = instance.getIp();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of getPuerto method, of class ConexionMysql.
     */
    @Test
    public void testGetPuerto() {
        System.out.println("getPuerto");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "3306";
        String result = instance.getPuerto();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of getPs method, of class ConexionMysql.
     */
    @Test
    public void testGetPs() {
        System.out.println("getPs");
        ConexionMysql instance = new ConexionMysql();
        PreparedStatement expResult = null;
        PreparedStatement result = instance.getPs();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of getRs method, of class ConexionMysql.
     */
    @Test
    public void testGetRs() {
        System.out.println("getRs");
        ConexionMysql instance = new ConexionMysql();
        ResultSet expResult = null;
        ResultSet result = instance.getRs();
        assertEquals(expResult, result);
       
    }

    /**
     * Test of getCadena method, of class ConexionMysql.
     */
    @Test
    public void testGetCadena() {
        System.out.println("getCadena");
        ConexionMysql instance = new ConexionMysql();
        String expResult = "";
        String result = instance.getCadena();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setConectar method, of class ConexionMysql.
     */
    @Test
    public void testSetConectar() {
        System.out.println("setConectar");
        Connection conectar = null;
        ConexionMysql instance = new ConexionMysql();
        instance.setConectar(conectar);
        
    }

    /**
     * Test of setUsuario method, of class ConexionMysql.
     */
    @Test
    public void testSetUsuario() {
        System.out.println("setUsuario");
        String usuario = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setUsuario(usuario);
        
    }

    /**
     * Test of setContrasenia method, of class ConexionMysql.
     */
    @Test
    public void testSetContrasenia() {
        System.out.println("setContrasenia");
        String contrasenia = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setContrasenia(contrasenia);
        
    }

    /**
     * Test of setBd method, of class ConexionMysql.
     */
    @Test
    public void testSetBd() {
        System.out.println("setBd");
        String bd = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setBd(bd);
        
    }

    /**
     * Test of setIp method, of class ConexionMysql.
     */
    @Test
    public void testSetIp() {
        System.out.println("setIp");
        String ip = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setIp(ip);
        
    }

    /**
     * Test of setPuerto method, of class ConexionMysql.
     */
    @Test
    public void testSetPuerto() {
        System.out.println("setPuerto");
        String puerto = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setPuerto(puerto);
       
    }

    /**
     * Test of setPs method, of class ConexionMysql.
     */
    @Test
    public void testSetPs() {
        System.out.println("setPs");
        PreparedStatement ps = null;
        ConexionMysql instance = new ConexionMysql();
        instance.setPs(ps);
        
    }

    /**
     * Test of setRs method, of class ConexionMysql.
     */
    @Test
    public void testSetRs() {
        System.out.println("setRs");
        ResultSet rs = null;
        ConexionMysql instance = new ConexionMysql();
        instance.setRs(rs);
        
    }

    /**
     * Test of setCadena method, of class ConexionMysql.
     */
    @Test
    public void testSetCadena() {
        System.out.println("setCadena");
        String cadena = "";
        ConexionMysql instance = new ConexionMysql();
        instance.setCadena(cadena);
        
    }
    
}
