package bioimagen.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//clase de la conexion con la base de datos en sql server
public class Conexion {
	
	private static final String URL = "jdbc:sqlserver://localhost\\SQLEXPRESS;"
        + "databaseName=BioImagen;"
        + "user=sa;"//usuario del servidor
        + "password=Angelito123;" //la contrasena del sas en el servidor  
        + "encrypt=true;"
        + "trustServerCertificate=true;";
    
    public static Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");// Cargamos el driver
            con = DriverManager.getConnection(URL);
            System.out.println("Conexion exitosa");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver JDBC.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos.");
            e.printStackTrace();
        }
        return con;
    }
}
