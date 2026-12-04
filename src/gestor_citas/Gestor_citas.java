/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestor_citas;

import gestor_citas.coneccion.coneccion;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author yasepbrinez
 */
public class Gestor_citas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Connection run = coneccion.iniciar();
        
        if (run != null ){
            System.out.println("CONEXION EXITOSA....");
            login lg = new login();
            lg.setVisible(true);
        }else {
            System.err.println("OCURRIO ALGO....");
        
        }
        
        
    }
    
}
