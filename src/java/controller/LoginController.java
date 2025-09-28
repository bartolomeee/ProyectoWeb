
package controller;

import gestorBD.GestorUsuarios;
import java.io.IOException;
import java.io.Serializable;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.ComponentSystemEvent;
import models.Usuarios;
import org.mindrot.jbcrypt.BCrypt;

@ManagedBean(name = "loginControlador")
@SessionScoped
public class LoginController implements Serializable{
    private String correo;
    private String password;
    private Usuarios user;

     private GestorUsuarios gestorUsuario; // Corregir el nombre de la variable

    public LoginController() {
        gestorUsuario = new GestorUsuarios(); // Inicializar la variable correctamente
    }
    
    public String iniciarSesion() throws IOException {
        Usuarios usuario = gestorUsuario.obtenerUsuarioPorCorreo(correo);

        if (usuario != null && BCrypt.checkpw(password, usuario.getPassword())) {
            user = usuario;

            if (usuario.getId_rol() == 1) {
                return "dashboard.xhtml?faces-redirect=true";
            } else if (usuario.getId_rol() == 2) {
                return "index.xhtml?faces-redirect=true";
            }
        }

        // Mostrar mensaje de error si las credenciales son incorrectas
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Credenciales incorrectas."));
        return null;
    }

    public void cerrarSesion() throws IOException {
    user = null;
    ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
    externalContext.invalidateSession();
    FacesContext.getCurrentInstance().getExternalContext().redirect("login.xhtml");
}


    public void validar() throws IOException {
        if (user.getId_rol()!= 1) {

            FacesContext.getCurrentInstance().getExternalContext().redirect("login.xhtml");
        }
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

    public Usuarios getUser() {
        return user;
    }

    public void setUser(Usuarios user) {
        this.user = user;
    }
    
    
}
