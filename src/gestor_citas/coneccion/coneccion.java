/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestor_citas.coneccion;
import java.sql.Connection;
import java.sql.SQLDataException;
import java.sql.*;
import java.sql.DriverManager;
/**
 *
 * @author yasepbrinez
 */
public class coneccion {
    private static final String url ="jdbc:mysql://localhost/sistema_citas";
    public static final String usu ="yasepdejesusb@gmail.com";
    public static final String pw ="yulisa250423";
    
    public static Connection run = null;
    public static final Connection iniciar() throws SQLException{
    
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            run = DriverManager.getConnection(url, usu, pw);
            System.out.println("conectado correcatamente...");
            
        } catch (ClassNotFoundException e) {
            System.err.println("error en la coneccion....");
        }
        return run;
       
    
    }
    
        public static boolean cerrar() {

        try {
            if (run != null && !run.isClosed()) {
                run.close();
            }

            run = null;
            System.out.println("Conexión cerrada correctamente.");

            return true;

        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: "
                    + e.getMessage());

            return false;
        }
    }
}
