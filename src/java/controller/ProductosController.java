package controller;

import gestorBD.GestorProductos;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import models.Producto;
import org.primefaces.model.file.UploadedFile;

@ManagedBean(name = "productosControlador")
@RequestScoped
public class ProductosController {

    private int idProducto;
    private String nombreProducto;
    private int idCategoria;
    private String categoria;
    private int idMarca;
    private String marca;
    private int idUso;
    private String uso;
    private int idEstado;
    private String estado;
    private double precioInicial;
    private double precioVenta;
    private double descuento;
    private String rutaImagen;
    private String descripcion;
    private String especificaciones;
    private int stock;
    private UploadedFile imagen;
    private ArrayList<Producto> listaProductos;
    private Producto producto;

 
 

    private GestorProductos gestorProducto; // Corregir el nombre de la variable

    public ProductosController() {
        gestorProducto = new GestorProductos(); // Inicializar la variable correctamente
    }

    public void agregarProducto() throws IOException {

        double descuentoDecimal = descuento / 100.0;
        double venta = precioInicial - (precioInicial * descuentoDecimal);

        String rutaProductos = "D:/JavaCurso/ProyectoWeb/web/images/productos/";
        

// Nombre del archivo a partir del nombre del producto
        String nombreArchivo = nombreProducto.replace(" ", "") + ".png";
        String rutaCompleta = rutaProductos + nombreArchivo;
        String rutaestatica = "images/productos/" + nombreArchivo;          

        if (imagen != null) {
            try (InputStream inputStream = imagen.getInputStream()) {
                // Lee los bytes del archivo y guárdalos en un ByteArrayOutputStream
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                byte[] bytes = outputStream.toByteArray();

                // Guarda los bytes de la imagen en la ubicación especificada
                try (OutputStream fileOutputStream = new FileOutputStream(rutaCompleta)) {
                    fileOutputStream.write(bytes);
                } catch (IOException e) {
                    e.printStackTrace();
                    // Manejo de error si ocurre algún problema al guardar el archivo
                }
            } catch (IOException e) {
                e.printStackTrace();
                // Manejo de error si ocurre algún problema al leer los bytes de la imagen
            }
        }

        Producto temporal = new Producto(nombreProducto, idCategoria, idMarca, idUso, idEstado, precioInicial, venta, descuento, rutaestatica, descripcion, especificaciones, stock);

        boolean exito = false;
        exito = gestorProducto.registrarProducto(temporal);
        if (exito) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("productosDashboard.xhtml");
        }
    }
   
    public void eliminarProducto(int id) {
        Producto temporal = gestorProducto.obtenerDatos(id);

        if (temporal != null) {
            gestorProducto.eliminarProducto(id);

            String rutaCompleta = "D:/JavaCurso/ProyectoWeb/web/" + temporal.getRutaImagen();

            File archivoEliminar = new File(rutaCompleta);
            archivoEliminar.delete();
        }
    }

    public void resetProducto() throws IOException {
        //FacesContext.getCurrentInstance().getExternalContext().redirect("productosDashboard.xhtml");
         nombreProducto = "";
        categoria = "";
        marca = "";
        uso = "";
        precioInicial = 0;
        precioVenta = 0;
        descuento = 0;
        rutaImagen = "";
        descripcion = "";
        especificaciones = "";
        stock = 0;
        imagen = null;
    }
    
    public void obtenerDatos(){
        Producto temporal = gestorProducto.obtenerDatos(idProducto);
        nombreProducto = temporal.getNombreProducto();
        categoria = temporal.getCategoria();
        marca = temporal.getMarca();
        uso = temporal.getUso();
        precioInicial = temporal.getPrecioInicial();
        descuento = temporal.getDescuento();
        rutaImagen = temporal.getRutaImagen();
        descripcion = temporal.getDescripcion();
        especificaciones = temporal.getEspecificaciones();
        stock = temporal.getStock();
    }
    
    public void editarProducto() throws IOException{
        Producto temp = gestorProducto.obtenerDatos(idProducto);
        
        double descuentoDecimal = descuento / 100.0;
        double venta = precioInicial - (precioInicial * descuentoDecimal);
         String rutaestatica ="";         

        if (imagen != null) {
            String rutaInicial = "D:/JavaCurso/ProyectoWeb/web/" + temp.getRutaImagen();
            String nombreArchivo = nombreProducto.replace(" ", "") + ".png";
            rutaestatica = "images/productos/" + nombreArchivo;
            String rutaCompleta = "D:/JavaCurso/ProyectoWeb/web/images/productos/" +nombreArchivo;
             
            File archivoEliminar = new File(rutaInicial);
            archivoEliminar.delete();
            
            try (InputStream inputStream = imagen.getInputStream()) {
                // Lee los bytes del archivo y guárdalos en un ByteArrayOutputStream
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                byte[] bytes = outputStream.toByteArray();

                // Guarda los bytes de la imagen en la ubicación especificada
                try (OutputStream fileOutputStream = new FileOutputStream(rutaCompleta)) {
                    fileOutputStream.write(bytes);
                } catch (IOException e) {
                    e.printStackTrace();
                    // Manejo de error si ocurre algún problema al guardar el archivo
                }
            } catch (IOException e) {
                e.printStackTrace();
                // Manejo de error si ocurre algún problema al leer los bytes de la imagen
            }
        } else {
            String rutaInicial = "D:/JavaCurso/ProyectoWeb/web/" + temp.getRutaImagen();
            String nombreArchivo = nombreProducto.replace(" ", "") + ".png";
            rutaestatica = "images/productos/" + nombreArchivo;
              File archivoInicial = new File(rutaInicial);
              File archivoFinal = new File(archivoInicial.getParent(), nombreArchivo);
              archivoInicial.renameTo(archivoFinal);
        }
        

        Producto temporal = new Producto(idProducto, nombreProducto, idCategoria, idMarca, idUso, idEstado, precioInicial, venta, descuento, rutaestatica, descripcion, especificaciones, stock);

        boolean exito = false;
        exito = gestorProducto.editarProducto(temporal);
        if (exito) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("productosDashboard.xhtml");
        }
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getIdUso() {
        return idUso;
    }

    public void setIdUso(int idUso) {
        this.idUso = idUso;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecioInicial() {
        return precioInicial;
    }

    public void setPrecioInicial(double precioInicial) {
        this.precioInicial = precioInicial;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }


    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEspecificaciones() {
        return especificaciones;
    }

    public void setEspecificaciones(String especificaciones) {
        this.especificaciones = especificaciones;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public UploadedFile getImagen() {
        return imagen;
    }

    public void setImagen(UploadedFile imagen) {
        this.imagen = imagen;
    }

       public ArrayList<Producto> getListaProductos() {
        return gestorProducto.listarProductos();
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }
    
    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    
}
