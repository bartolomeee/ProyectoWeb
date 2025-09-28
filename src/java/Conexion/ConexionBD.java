package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    public static Connection con;
    public static String bd = "proyectodesarrollo";
    public static String usuario = "root";
    public static String pass = "";
    public static String url="jdbc:mysql://localhost:3309/"+bd+"?autoReconnect=true&useSSL=false";

    public static Connection abrir() throws ClassNotFoundException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, usuario, pass);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return con;
    }
    
    public static void cerrar(){
        try {
            if(con != null){
                con.close();
            }
        } catch (Exception e) {
            System.out.println("Error no se puedo cerrar la conexion");
        }
    }
}
