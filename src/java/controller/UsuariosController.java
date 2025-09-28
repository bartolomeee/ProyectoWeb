
package controller;


import gestorBD.GestorUsuarios;
import java.io.IOException;
import java.util.ArrayList;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import models.Usuarios;
import org.mindrot.jbcrypt.BCrypt;


@ManagedBean(name = "usuariosControlador")
@RequestScoped
public class UsuariosController {
    private int id_usuario;
    private String nombre;
    private String apellido;
    private String dni;
    private String correo;
    private String password;
    private int id_rol;
    private String celular;
    private ArrayList<Usuarios> listaUsuarios;

    private GestorUsuarios gestorUsuario; // Corregir el nombre de la variable


    public UsuariosController() {
        gestorUsuario = new GestorUsuarios(); // Inicializar la variable correctamente
    }
    
 
   private String encriptarPassword(String password) {
    String salt = BCrypt.gensalt();
    String hashedPassword = BCrypt.hashpw(password, salt);
    return hashedPassword;
}
    
    public void registrarUsuario() throws IOException {
    // Encriptar la contraseña antes de registrar al usuario
    String contraseñaEncriptada = encriptarPassword(password);

    Usuarios usuario = new Usuarios(nombre, apellido, dni, correo, contraseñaEncriptada, id_rol, celular);
    boolean exito = false;
    exito = gestorUsuario.registrarUsuario(usuario);
    if (exito) {
        
        FacesContext.getCurrentInstance().getExternalContext().redirect("login.xhtml");
    }
}
    
    
    
    
    
    
    
    
    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getId_rol() {
        return id_rol;
    }

    public void setId_rol(int id_rol) {
        this.id_rol = id_rol;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public ArrayList<Usuarios> getListaUsuarios() {
        return gestorUsuario.listarUsuarios();
    }

    public void setListaUsuarios(ArrayList<Usuarios> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }


    
    
    
    
    
}
