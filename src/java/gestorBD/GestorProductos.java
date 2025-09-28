
package gestorBD;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Producto;


public class GestorProductos {

    PreparedStatement stm = null; 
    Connection conn = null; 
    ResultSet rs;

    
    public String obtenerNombreMarca(int idMarca) {
    String sql = "SELECT nombre FROM marca WHERE id_marca = ?";
    String nombreMarca = null; // Valor predeterminado en caso de que no se encuentre el nombre.

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setInt(1, idMarca);
        rs = stm.executeQuery();

        if (rs.next()) {
            nombreMarca = rs.getString("nombre");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return nombreMarca;
}
    
    public String obtenerNombreCategoria(int idCategoria) {
    String sql = "SELECT nombre FROM categoria WHERE id_categoria = ?";
    String nombreCategoria = null; // Valor predeterminado en caso de que no se encuentre el nombre.

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setInt(1, idCategoria);
        rs = stm.executeQuery();

        if (rs.next()) {
            nombreCategoria = rs.getString("nombre");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return nombreCategoria;
}

    public String obtenerNombreUso(int idUso) {
    String sql = "SELECT nombre FROM uso WHERE id_uso = ?";
    String nombreUso = null; // Valor predeterminado en caso de que no se encuentre el nombre.

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setInt(1, idUso);
        rs = stm.executeQuery();

        if (rs.next()) {
            nombreUso = rs.getString("nombre");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return nombreUso;
}


    
    
    public boolean registrarProducto(Producto producto) {
        boolean exito = false;
        int idEstado = 1;


        String sql = "INSERT INTO productos (Nombre_producto, id_categoria, id_marca, id_uso, Precio_inicial, Precio_venta, Descuento, rutaImagen, Descripcion, Especificaciones, Stock, id_estado) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = ConexionBD.abrir();
            stm = conn.prepareStatement(sql);
            stm.setString(1, producto.getNombreProducto());
            stm.setInt(2, producto.getIdCategoria());
            stm.setInt(3, producto.getIdMarca());
            stm.setInt(4, producto.getIdUso());
            stm.setDouble(5, producto.getPrecioInicial());
            stm.setDouble(6, producto.getPrecioVenta());
            stm.setDouble(7, producto.getDescuento());
            stm.setString(8, producto.getRutaImagen());
            stm.setString(9, producto.getDescripcion());
            stm.setString(10, producto.getEspecificaciones());
            stm.setInt(11, producto.getStock());
            stm.setInt(12, idEstado);

            int filasInsertadas = stm.executeUpdate();
            exito = filasInsertadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }
    
   public ArrayList<Producto> listarProductos() {
    ArrayList<Producto> listaProductos = new ArrayList<>();

    String sql = "SELECT * FROM productos WHERE id_estado = 1";

    try (Connection conn = ConexionBD.abrir();
         PreparedStatement stm = conn.prepareStatement(sql);
         ResultSet rs = stm.executeQuery()) {

        while (rs.next()) {
            Producto producto = new Producto();
            producto.setIdProducto(rs.getInt("id_producto"));
            producto.setNombreProducto(rs.getString("Nombre_producto"));
            producto.setIdCategoria(rs.getInt("id_categoria"));
            producto.setIdMarca(rs.getInt("id_marca"));
            producto.setIdUso(rs.getInt("id_uso"));
            producto.setPrecioInicial(rs.getDouble("Precio_inicial"));
            producto.setPrecioVenta(rs.getDouble("Precio_venta"));
            producto.setDescuento(rs.getDouble("Descuento"));
            producto.setRutaImagen(rs.getString("rutaImagen"));
            producto.setDescripcion(rs.getString("Descripcion"));
            producto.setEspecificaciones(rs.getString("Especificaciones"));
            producto.setStock(rs.getInt("Stock"));
            producto.setIdEstado(rs.getInt("id_estado"));
            producto.setMarca(obtenerNombreMarca(producto.getIdMarca()));
            producto.setCategoria(obtenerNombreCategoria(producto.getIdCategoria()));
            producto.setUso(obtenerNombreUso(producto.getIdUso()));

            listaProductos.add(producto);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    }

    return listaProductos;
}

    
    public boolean eliminarProducto(int idProducto) {
        boolean exito = false;
        
        String sqlBuscarProducto = "SELECT * FROM productos WHERE id_producto = ?";
        String sqlActualizarEstado = "UPDATE productos SET id_estado = 2 WHERE id_producto = ?";

        try {
            conn = ConexionBD.abrir();

            // Buscar el producto con el ID dado
            PreparedStatement stmBuscar = conn.prepareStatement(sqlBuscarProducto);
            stmBuscar.setInt(1, idProducto);
            ResultSet rs = stmBuscar.executeQuery();

            if (rs.next()) {
                // El producto existe, actualiza su id_estado a 2 para marcarlo como eliminado
                PreparedStatement stmActualizar = conn.prepareStatement(sqlActualizarEstado);
                stmActualizar.setInt(1, idProducto);
                int filasActualizadas = stmActualizar.executeUpdate();
                
                exito = filasActualizadas > 0;
            }

            // Cerrar recursos
            rs.close();
            stmBuscar.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            ConexionBD.cerrar();
        }

        return exito;
    }
    
    public Producto obtenerDatos(int idProducto) {
    Producto producto = null;
    String sql = "SELECT * FROM productos WHERE id_producto = ?";

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setInt(1, idProducto);
        ResultSet rs = stm.executeQuery();

        if (rs.next()) {
            producto = new Producto();
            producto.setIdProducto(rs.getInt("id_producto"));
            producto.setNombreProducto(rs.getString("Nombre_producto"));
            producto.setIdCategoria(rs.getInt("id_categoria"));
            producto.setIdMarca(rs.getInt("id_marca"));
            producto.setIdUso(rs.getInt("id_uso"));
            producto.setPrecioInicial(rs.getDouble("Precio_inicial"));
            producto.setPrecioVenta(rs.getDouble("Precio_venta"));
            producto.setDescuento(rs.getDouble("Descuento"));
            producto.setRutaImagen(rs.getString("rutaImagen"));
            producto.setDescripcion(rs.getString("Descripcion"));
            producto.setEspecificaciones(rs.getString("Especificaciones"));
            producto.setStock(rs.getInt("Stock"));
            producto.setIdEstado(rs.getInt("id_estado"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return producto;
}
    
    public boolean editarProducto(Producto producto) {
    boolean exito = false;

    String sql = "UPDATE productos SET Nombre_producto = ?, id_categoria = ?, id_marca = ?, id_uso = ?, Precio_inicial = ?, Precio_venta = ?, Descuento = ?, rutaImagen = ?, Descripcion = ?, Especificaciones = ?, Stock = ? WHERE id_producto = ?";

    try {
        conn = ConexionBD.abrir();
        stm = conn.prepareStatement(sql);
        stm.setString(1, producto.getNombreProducto());
        stm.setInt(2, producto.getIdCategoria());
        stm.setInt(3, producto.getIdMarca());
        stm.setInt(4, producto.getIdUso());
        stm.setDouble(5, producto.getPrecioInicial());
        stm.setDouble(6, producto.getPrecioVenta());
        stm.setDouble(7, producto.getDescuento());
        stm.setString(8, producto.getRutaImagen());
        stm.setString(9, producto.getDescripcion());
        stm.setString(10, producto.getEspecificaciones());
        stm.setInt(11, producto.getStock());
        stm.setInt(12, producto.getIdProducto());

        int filasActualizadas = stm.executeUpdate();
        exito = filasActualizadas > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(GestorProductos.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ConexionBD.cerrar();
    }

    return exito;
}


}


