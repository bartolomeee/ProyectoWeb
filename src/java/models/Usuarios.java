
package models;


public class Usuarios {
    private int id_usuario;
    private String nombre;
    private String apellido;
    private String dni;
    private String correo;
    private String password;
    private int id_rol;
    private String rol;
    private String celular;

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

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    

    public Usuarios(String nombre, String apellido, String dni, String correo, String password, int id_rol, String celular) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.correo = correo;
        this.password = password;
        this.id_rol = id_rol;
        this.celular = celular;
    }

    public Usuarios() {
    }

    public Usuarios(int id_usuario, String nombre, String apellido, String dni, String correo, String password, int id_rol, String rol, String celular) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.correo = correo;
        this.password = password;
        this.id_rol = id_rol;
        this.rol = rol;
        this.celular = celular;
    }

   
    
    
    
    
}
