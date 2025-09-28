
package gestorBD;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Usuarios;


public class GestorUsuarios {
    PreparedStatement stm = null; 
    Connection conn = null; 
    ResultSet rs;
    
     public boolean registrarUsuario(Usuarios usuario) {
        boolean exito = false;

        int id_rol = 2;
        String sql = "INSERT INTO usuarios (nombre, apellido, dni, correo, password, id_rol, celular) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setString(1, usuario.getNombre());
            stm.setString(2, usuario.getApellido());
            stm.setString(3, usuario.getDni());
            stm.setString(4, usuario.getCorreo());
            stm.setString(5, usuario.getPassword());
            stm.setInt(6,  id_rol);
            stm.setString(7, usuario.getCelular());

            int filasInsertadas = stm.executeUpdate();
            exito = filasInsertadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }
     
     public Usuarios obtenerUsuarioPorCorreo(String correo) {
    Usuarios usuario = new Usuarios();
    String sql = "SELECT * FROM usuarios WHERE correo = ?";
    String rol = null;

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setString(1, correo);

        rs = stm.executeQuery();

        if (rs.next()) {
            int idUsuario = rs.getInt("id_usuario");
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            String dni = rs.getString("dni");
            String correoUsuario = rs.getString("correo");
            String password = rs.getString("password");
            int idRol = rs.getInt("id_rol");
            String celular = rs.getString("celular");
            
            rol = obtenerRolPorId(idRol);

            usuario = new Usuarios(idUsuario, nombre, apellido, dni, correo, password, idRol, rol, celular);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorUsuarios.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return usuario;
}
     
     public String obtenerRolPorId(int idRol) {
    String rol = null;
    String sql = "SELECT * FROM roles WHERE id_rol = ?";

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setInt(1, idRol);

        rs = stm.executeQuery();

        if (rs.next()) {
            String nombreRol = rs.getString("rol");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorUsuarios.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return rol;
}
     
   public ArrayList<Usuarios> listarUsuarios() {
        ArrayList<Usuarios> usuariosList = new ArrayList<>();

        String sql = "SELECT nombre, apellido, dni, correo, password, id_rol, celular " +
                     "FROM usuarios " +
                     "WHERE id_rol <> 1"; // Filter out users with id_rol equal to 1

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);

            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Usuarios usuario = new Usuarios();
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setDni(rs.getString("dni"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setPassword(rs.getString("password"));
                usuario.setId_rol(rs.getInt("id_rol"));
                usuario.setCelular(rs.getString("celular"));

                usuariosList.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return usuariosList;
    }

}
