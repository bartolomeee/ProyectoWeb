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
import models.Uso;

/**
 *
 * @author JORGE ANTHONY
 */
public class GestorUsos {
      PreparedStatement stm = null;
    Connection conn = null;

    public ArrayList<Uso> listarUsos() {
        ArrayList<Uso> usos = new ArrayList<>();
        String sql = "SELECT * FROM uso";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Uso uso = new Uso();
                uso.setIdUso(rs.getInt("id_uso"));
                uso.setUso(rs.getString("nombre"));
                usos.add(uso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return usos;
    }

    public Uso obtenerDatos(Uso uso) {
        String sql = "SELECT * FROM uso WHERE id_uso = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, uso.getIdUso());
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                uso = new Uso();
                uso.setIdUso(rs.getInt("id_uso"));
                uso.setUso(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return uso;
    }

    public boolean agregarUso(Uso uso) {
        boolean exito = false;
        String sql = "INSERT INTO uso (nombre) VALUES (?)";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setString(1, uso.getUso());

            int filasAfectadas = stm.executeUpdate();

            // Verificar si se insertó al menos una fila
            if (filasAfectadas > 0) {
                exito = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }

    public boolean editarUso(Uso uso) {
        boolean exito = false;
        String sql = "UPDATE uso SET nombre = ? WHERE id_uso = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            // Aquí debes establecer el nuevo valor del uso antes de ejecutar la consulta
            stm.setString(1, uso.getUso());
            stm.setInt(2, uso.getIdUso());
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }

    public boolean eliminarUso(int idUso) {
        boolean exito = false;
        String sql = "DELETE FROM uso WHERE id_uso = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, idUso);
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }
    
}
