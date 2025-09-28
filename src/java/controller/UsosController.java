
package controller;

import gestorBD.GestorUsos;
import java.io.IOException;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import models.Uso;


@ManagedBean(name = "usosControlador")
@RequestScoped
public class UsosController {
    
    private int id;
    private String nombre;
    private ArrayList<Uso> listaUsos;
    Uso uso;

    private GestorUsos gestorUso; 

      
    public UsosController() {
        gestorUso = new GestorUsos();
    }
    
    
    public void resetUso() throws IOException {
        nombre = ""; // Restablecer el valor del input a una cadena vacía
    }

    public void agregarUso() throws IOException { 
    Uso uso = new Uso(nombre);
    boolean resultado= gestorUso.agregarUso(uso);
    if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("usos.xhtml");
        } 
    }

    public void obtenerDatos() throws IOException {
        Uso temporal = new Uso(id);
          temporal = gestorUso.obtenerDatos(temporal);
          nombre=temporal.getUso();
    }

   

    public void editarUso() throws IOException {
         Uso uso = new Uso(id, nombre);
        boolean resultado = gestorUso.editarUso(uso);
        if (resultado) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("usos.xhtml");
        } 
    }

    public boolean eliminarUso(int id) {
        return gestorUso.eliminarUso(id);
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

    public ArrayList<Uso> getListaUsos() {
        return gestorUso.listarUsos();
    }

    public void setListaUsos(ArrayList<Uso> listaUsos) {
        this.listaUsos = listaUsos;
    }

    public Uso getUso() {
        return uso;
    }

    public void setUso(Uso uso) {
        this.uso = uso;
    }
    
    
}
