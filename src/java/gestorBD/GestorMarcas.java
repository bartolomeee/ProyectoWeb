/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestorBD;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Marca;

/**
 *
 * @author JORGE ANTHONY
 */
public class GestorMarcas {

    PreparedStatement stm = null;
    Connection conn = null;

    public ArrayList<Marca> listarMarcas() {
        ArrayList<Marca> marcas = new ArrayList<>();
        String sql = "SELECT * FROM marca";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Marca marca = new Marca();
                marca.setIdMarca(rs.getInt("id_marca"));
                marca.setMarca(rs.getString("nombre"));
                marcas.add(marca);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorMarcas.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return marcas;
    }

    public Marca obtenerMarca(Marca marca) {
        String sql = "SELECT * FROM marca WHERE id_marca = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, marca.getIdMarca());
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                marca = new Marca();
                marca.setIdMarca(rs.getInt("id_marca"));
                marca.setMarca(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorMarcas.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return marca;
    }

    public boolean agregarMarca(Marca marca) {
        boolean exito = false;
        String sql = "INSERT INTO marca (nombre) VALUES (?)";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setString(1, marca.getMarca());

            int filasAfectadas = stm.executeUpdate();

            // Verificar si se insertó al menos una fila
            if (filasAfectadas > 0) {
                exito = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorMarcas.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }

    public boolean editarMarca(Marca marca) {
        boolean exito = false;
        String sql = "UPDATE marca SET nombre = ? WHERE id_marca = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            // Aquí debes establecer el nuevo valor de la marca antes de ejecutar la consulta
            stm.setString(1, marca.getMarca());
            stm.setInt(2, marca.getIdMarca());
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorMarcas.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }

    public boolean eliminarMarca(int idMarca) {
        boolean exito = false;
        String sql = "DELETE FROM marca WHERE id_marca = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, idMarca);
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorMarcas.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }
}