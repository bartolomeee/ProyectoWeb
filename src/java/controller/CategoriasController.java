
package controller;


import gestorBD.GestorCategorias;
import java.io.IOException;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import models.Categorias;


@ManagedBean(name = "categoriasControlador")
@RequestScoped
public class CategoriasController {
    private int id;
    private String nombre;
    private ArrayList<Categorias> listarCategorias;
    Categorias categoria;
    
    
    private GestorCategorias gestorCategoria; // Corregir el nombre de la variable

      
    public CategoriasController() {
        gestorCategoria = new GestorCategorias(); // Inicializar la variable correctamente
    }
    
    public void resetCategoria() throws IOException {
        nombre = ""; // Restablecer el valor del input a una cadena vacía
    }

    public void agregarCategoria() throws IOException { 
    Categorias categoria = new Categorias(nombre);
    boolean resultado= gestorCategoria.agregarCategoria(categoria);
    if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("categorias.xhtml");
        } 
    }

    public void obtenerDatos() throws IOException {
        Categorias temporal = new Categorias(id);
          categoria = gestorCategoria.obtenerDatos(temporal);
          nombre=categoria.getCategoria();
    }

   

    public void editarCategoria() throws IOException {
         Categorias categoria = new Categorias(id, nombre);
        boolean resultado = gestorCategoria.editarCategoria(categoria);
        if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("categorias.xhtml");
        } 
    }

    public boolean eliminarCategoria(int id) {
        return gestorCategoria.eliminarCategoria(id);
    }

    public int getId() {return id;}

    public void setId(int id) {this.id = id; }

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public ArrayList<Categorias> getListarCategorias() { 
 
        return gestorCategoria.listarCategorias();}

    public Categorias getCategoria() {
        return categoria;
    }

  
}
