package models;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
public class ConexionMysql {
    Connection conectar = null;
    String usuario ="";
    String contrasenia ="";
    String bd ="ocm_nomina";
    String ip ="localhost";
    String puerto ="3306";
    PreparedStatement ps = null;
    ResultSet rs = null;
    String cadena ="jdbc:mysql://"+ip+":"+puerto+"/"+bd;

    public ConexionMysql() {
    }
    
    public Connection establecerConexion(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena,usuario,contrasenia);
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"No se conecto a la base de datos Error: "+e.toString());
        }
        return conectar;
    }
    
    public void cerrarConexion(){
        try{
            if(conectar != null){
                conectar.close();
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"Error al querere terminar la conexión a la base de datos: "+e.toString());
        }
    }

    public void exportarBaseDeDatos() {
        // Obtener la fecha y hora actual para agregar al nombre del archivo
        SimpleDateFormat sdf = new SimpleDateFormat("ss_mm_HH_dd_MM_yyyy");
        String timestamp = sdf.format(new Date());
 
        // Ruta del archivo de salida con la extensión .sql
        String archivoSalida = "C:\\Users\\Dell\\Desktop\\esc\\Uni\\6\\ingenieria_software\\respaldo\\ocm_respaldo_"+timestamp+".sql";

        // Comando mysqldump para exportar la base de datos
        String comando = "mysqldump -u " + this.usuario + " -p" + this.contrasenia + " " + this.bd + " -r " + archivoSalida;

        try {
            // Ejecutar el comando
            Process proceso = Runtime.getRuntime().exec(comando);

            // Esperar a que el proceso termine
            int procesoCompletado = proceso.waitFor();

            // Verificar si el proceso se completó correctamente
            if (procesoCompletado == 0) {
                JOptionPane.showMessageDialog(null,"La base de datos fue exportada exitosamente a: " + archivoSalida);
            } else {
                JOptionPane.showMessageDialog(null,"Hubo un error durante la exportación.");
            }

        } catch (IOException | InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public static void crearUsuario(String usuario, String contrasenia, ConexionMysql con){
    try {
        // 1. Establecer la conexión
        Connection conn = con.establecerConexion();

        // 2. Crear el usuario
        String sqlCrearUsuario = "CREATE USER ?@'localhost' IDENTIFIED BY ?";
        try (PreparedStatement crearUsuarioStmt = conn.prepareStatement(sqlCrearUsuario)) {
            crearUsuarioStmt.setString(1, usuario);  // Sustituye el "?" por el nombre del usuario
            crearUsuarioStmt.setString(2, contrasenia);  // Sustituye el "?" por la contraseña del nuevo usuario
            crearUsuarioStmt.executeUpdate();
        }

        // 3. Otorgar permisos
        String sqlOtorgarPermisos = "GRANT SELECT, INSERT, UPDATE, DELETE ON ocm_nomina.* TO ?@'localhost'";
        try (PreparedStatement otorgarPermisosStmt = conn.prepareStatement(sqlOtorgarPermisos)) {
            otorgarPermisosStmt.setString(1, usuario);  // Sustituye el "?" por el nombre del usuario
            otorgarPermisosStmt.executeUpdate();
        }

        // 4. Confirmar los permisos aplicados
        conn.createStatement().execute("FLUSH PRIVILEGES");

        JOptionPane.showMessageDialog(null,"Usuario creado exitosamente.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,"Algo salió mal en la creación del usuario: "+e.toString());
    }
}

    
    public Connection getConectar() {
        return conectar;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public String getBd() {
        return bd;
    }

    public String getIp() {
        return ip;
    }

    public String getPuerto() {
        return puerto;
    }

    public PreparedStatement getPs() {
        return ps;
    }

    public ResultSet getRs() {
        return rs;
    }

    public String getCadena() {
        return cadena;
    }

    public void setConectar(Connection conectar) {
        this.conectar = conectar;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setBd(String bd) {
        this.bd = bd;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public void setPs(PreparedStatement ps) {
        this.ps = ps;
    }

    public void setRs(ResultSet rs) {
        this.rs = rs;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
    
    
    
}
