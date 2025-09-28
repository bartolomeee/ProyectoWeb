/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import gestorBD.GestorMarcas;
import java.io.IOException;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import models.Marca;

@ManagedBean(name = "marcasControlador")
@RequestScoped
public class MarcasController {
    private int id;
    private String nombre;
    private ArrayList<Marca> listaCategorias;
    Marca marca;

    private GestorMarcas gestorMarca; 

      
    public MarcasController() {
        gestorMarca = new GestorMarcas();
    }
    
    
    public void resetMarca() throws IOException {
        nombre = ""; // Restablecer el valor del input a una cadena vacía
    }

    public void agregarMarca() throws IOException { 
    Marca marca = new Marca(nombre);
    boolean resultado= gestorMarca.agregarMarca(marca);
    if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("marcas.xhtml");
        } 
    }

    public void obtenerDatos() throws IOException {
        Marca temporal = new Marca(id);
          temporal = gestorMarca.obtenerMarca(temporal);
          nombre=temporal.getMarca();
    }

   

    public void editarMarca() throws IOException {
         Marca marca = new Marca(id, nombre);
        boolean resultado = gestorMarca.editarMarca(marca);
        if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("marcas.xhtml");
        } 
    }

    public boolean eliminarMarca(int id) {
        return gestorMarca.eliminarMarca(id);
    }
    
    
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Marca> getListaCategorias() {
        return gestorMarca.listarMarcas();
    }

    public void setListaCategorias(ArrayList<Marca> listarCategorias) {
        this.listaCategorias = listarCategorias;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    
    
    
    
}
