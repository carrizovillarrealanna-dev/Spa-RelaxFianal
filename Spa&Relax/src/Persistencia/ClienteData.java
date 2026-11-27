/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Persistencia;

import Modelo.Cliente;
import Modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author carri
 */
public class ClienteData {

    Conexion con = new Conexion();
    Connection conexion = con.conectar();

    public void guardarClinete(Cliente cliente) throws SQLException {
        String sql = " INSERT INTO Cliente( dni, nombreCompleto, telefono, edad,afecciones, estado) "
                + "VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, cliente.getDni());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getEdad());
            ps.setString(5, cliente.getAfecciones());
            ps.setBoolean(6, cliente.isEstado());
            int filas = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, " filas insertadas  " + filas);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, " no guardo alumno " + ex.getMessage());
        }
    }

    public void listarCliente() {
        String sql = " SELECT * FROM Cliente";
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet r = ps.executeQuery();

            while (r.next()) {

                int dni = r.getInt("dni");
                String nombreCompleto = r.getString("nombreCompleto");
                String telefono = r.getString("telefono");
                int edad = r.getInt("edad");
                String afecciones = r.getString("afecciones");
                boolean estado = r.getBoolean("estado");

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "error " + ex.getMessage());
        }

    }

    public void actualizarCliente(Cliente cliente) {

        String sql = "UPDATE cliente set  dni= ?, nombreCompleto=?, telefono=?, edad=?,afecciones=?, estado=?  WHERE codCli=?";
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, cliente.getDni());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getEdad());
            ps.setString(5, cliente.getAfecciones());
            ps.setBoolean(6, cliente.isEstado());
            ps.setInt(7, cliente.getCodCli());
            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, " Error al actualizar alumno " + ex.getMessage());
        }
    }

    public void bajaFisica(Cliente cliente) {

        String sql = "DELETE FROM cliente  WHERE codCli = ? ";
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
       
            ps.setInt(1,cliente.getCodCli());

            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, " error eliminar cliente  " + ex.getMessage());
        }
    }
    
    public void bajaLogica (Cliente cliente) {
        String sql = "UPDATE cliente set estado = false WHERE codCli = ? "; 
          try {
            PreparedStatement ps = conexion.prepareStatement(sql);
       
            ps.setInt(1,cliente.getCodCli());

            ps.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, " error eliminar cliente  " + ex.getMessage());
        }
        
    }

}
