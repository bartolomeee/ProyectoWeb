/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author JORGE ANTHONY
 */
public class Producto {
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

    public double obtenerPrecioventa(double precioInicial, double descuento) {
    double descuentoDecimal = descuento / 100.0;
    return precioInicial - (precioInicial * descuentoDecimal);
}

    
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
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

    public Producto(String nombreProducto, int idCategoria, int idMarca, int idUso, int idEstado, double precioInicial, double precioVenta, double descuento, String rutaImagen,String descripcion, String especificaciones, int stock) {
        this.nombreProducto = nombreProducto;
        this.idCategoria = idCategoria;
        this.idMarca = idMarca;
        this.idUso = idUso;
        this.idEstado = idEstado;
        this.precioInicial = precioInicial;
        this.precioVenta = precioVenta;
        this.descuento = descuento;
        this.rutaImagen = rutaImagen;
        this.descripcion = descripcion;
        this.especificaciones = especificaciones;
        this.stock = stock;
    }
    
    public Producto(int id, String nombreProducto, int idCategoria, int idMarca, int idUso, int idEstado, double precioInicial, double precioVenta, double descuento, String rutaImagen,String descripcion, String especificaciones, int stock) {
        this.idProducto = id;
        this.nombreProducto = nombreProducto;
        this.idCategoria = idCategoria;
        this.idMarca = idMarca;
        this.idUso = idUso;
        this.idEstado = idEstado;
        this.precioInicial = precioInicial;
        this.precioVenta = precioVenta;
        this.descuento = descuento;
        this.rutaImagen = rutaImagen;
        this.descripcion = descripcion;
        this.especificaciones = especificaciones;
        this.stock = stock;
    }
    

    public Producto() {
    }
    

    
    
}
