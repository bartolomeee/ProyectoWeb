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
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Categorias;

/**
 *
 * @author JORGE ANTHONY
 */
public class GestorCategorias {

    PreparedStatement stm = null; 
    Connection conn = null; 
    ResultSet rs;

  
    public ArrayList<Categorias> listarCategorias() {
    ArrayList<Categorias> categorias = new ArrayList<>();
    String sql = "SELECT * FROM categoria";

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        rs = stm.executeQuery();

        while (rs.next()) {
            Categorias categoria = new Categorias();
            categoria.setIdCategoria(rs.getInt("id_categoria"));
            categoria.setCategoria(rs.getString("nombre"));
            categorias.add(categoria);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }   catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorCategorias.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (stm != null) {
            try {
                stm.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        ConexionBD.cerrar();
    }

    return categorias;
}


   
  
    public Categorias obtenerDatos(Categorias categoria) {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, categoria.getIdCategoria());
            rs = stm.executeQuery();

            if (rs.next()) {
                categoria = new Categorias();
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setCategoria(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorCategorias.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            ConexionBD.cerrar();
        }

        return categoria;
    }


public boolean agregarCategoria(Categorias categoria) {
    boolean exito = false;
    String sql = "INSERT INTO categoria (nombre) VALUES (?)";

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setString(1, categoria.getCategoria()); // Obtenemos el nombre de la categoría del objeto Categorias

        int filasAfectadas = stm.executeUpdate();

        // Verificar si se insertó al menos una fila
        if (filasAfectadas > 0) {
            exito = true;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorCategorias.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return exito;
}





    public boolean editarCategoria(Categorias categoria) {
        boolean exito = false;
        String sql = "UPDATE categoria SET nombre = ? WHERE id_categoria = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            // Aquí debes establecer el nuevo valor de la categoría antes de ejecutar la consulta
            stm.setString(1, categoria.getCategoria());
            stm.setInt(2, categoria.getIdCategoria());
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorCategorias.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            ConexionBD.cerrar();
        }

        return exito;
    }


 
    public boolean eliminarCategoria(int id) {
        boolean exito = false;
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setInt(1, id);
            int filasAfectadas = stm.executeUpdate();
            exito = filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorCategorias.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (stm != null) {
                try {
                    stm.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            ConexionBD.cerrar();
        }

        return exito;
    }
    
}
