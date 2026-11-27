/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author carri
 */
public class Conexion {
      Connection conexion = null; 
    public Connection conectar() { 
        try {
           
            Class.forName("org.mariadb.jdbc.Driver"); 
            
       conexion = DriverManager.getConnection("jdbc:mariadb://localhost:3306/sist" , "root", ""); 
        } catch (ClassNotFoundException ex) {
           JOptionPane.showMessageDialog(null, "error cargar drver"  + ex.getLocalizedMessage());
        } catch (SQLException ex) {
     JOptionPane.showMessageDialog(null, "error conexion"  + ex.getLocalizedMessage());
        } 
 return conexion; 
}
}  

