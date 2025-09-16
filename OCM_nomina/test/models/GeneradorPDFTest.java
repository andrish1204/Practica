package models;

import java.io.File;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Dell
 */
public class GeneradorPDFTest {
    
    public GeneradorPDFTest() {
    }

    /**
     * Test of generarPdfNominaMensual method, of class GeneradorPDF.
     */
    @Test
    public void testGenerarPdfNominaMensual() {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        // Variables de prueba
        String anio = "2023";
        String mes = "10";
        String ruta = System.getProperty("user.home") + "/Desktop/Reporte_nomina_" + anio + 
                "_" + mes + ".pdf";
        
        // Crear una instancia del objeto que contiene el método
        GeneradorPDF reporte = new GeneradorPDF(conexion);

        // Ejecutar el método
        reporte.generarPdfNominaMensual(anio, mes);

        // Comprobar si el archivo fue generado
        File archivoPdf = new File(ruta);
        assertTrue("El archivo PDF debería existir.", archivoPdf.exists());
        assertTrue("El archivo PDF no debería estar vacío.", archivoPdf.length() > 0);

        // Limpieza (eliminar el archivo si se generó)
        archivoPdf.delete();
    }

    /**
     * Test of generarPdfNominaAnual method, of class GeneradorPDF.
     */
    @Test
    public void testGenerarPdfNominaAnual() {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Variable de prueba para el año
        String anio = "2023";
        
        // Generar la ruta donde se espera que se cree el archivo
        String ruta = System.getProperty("user.home") + "/Desktop/Reporte_nomina_anual_" + 
                anio + ".pdf";

        // Crear una instancia del objeto que contiene el método
        GeneradorPDF reporte = new GeneradorPDF(conexion);

        // Ejecutar el método para generar el PDF
        reporte.generarPdfNominaAnual(anio);

        // Crear un objeto File para verificar si el archivo fue generado correctamente
        File archivoPdf = new File(ruta);
        
        // Comprobar que el archivo existe y no está vacío
        assertTrue("El archivo PDF debería existir.", archivoPdf.exists());
        assertTrue("El archivo PDF no debería estar vacío.", archivoPdf.length() > 0);

        // Limpieza: eliminar el archivo si fue generado correctamente
        archivoPdf.delete();
    }

    /**
     * Test of generarPdfNominaDepartamento method, of class GeneradorPDF.
     */
    @Test
    public void testGenerarPdfNominaDepartamento() {
        ConexionMysql conexion = new ConexionMysql();
        conexion.setUsuario("administrador");
        conexion.setContrasenia("qwerty124");
        
        // Variables de prueba para el año, mes y departamento
        String anio = "2024";
        String mes = "09";
        String departamento = "Ventas";
        String departamentoNum = "2";  // ID del departamento de ejemplo
        
        // Generar la ruta donde se espera que se cree el archivo
        String ruta = System.getProperty("user.home") + "/Desktop/Reporte_nomina_departamento_" 
                      + departamento + "_" + mes + "_" + anio + ".pdf";

        // Crear una instancia del objeto que contiene el método
        GeneradorPDF reporte = new GeneradorPDF(conexion);

        // Ejecutar el método para generar el PDF
        reporte.generarPdfNominaDepartamento(anio, mes, departamento, departamentoNum);

        // Crear un objeto File para verificar si el archivo fue generado correctamente
        File archivoPdf = new File(ruta);
        
        // Comprobar que el archivo existe y no está vacío
        assertTrue("El archivo PDF debería existir.", archivoPdf.exists());
        assertTrue("El archivo PDF no debería estar vacío.", archivoPdf.length() > 0);

        // Limpieza: eliminar el archivo si fue generado correctamente
        archivoPdf.delete();
    }
    
}
