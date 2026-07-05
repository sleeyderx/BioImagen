package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import bioimagen.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

	Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Usuario user = null;
	String sql;
    /**
     * Método para validar las credenciales en el login
     * @param curpUsuario El CURP digitado por la trabajadora
     * @param password El password digitado
     * @return Un objeto Usuario si es correcto, o null si las credenciales fallan
     */
    public Usuario login(String curpUsuario, String password) {
        sql = "SELECT id_usu, nombre, usuario, cargo FROM usuarios WHERE usuario = ? AND password = ?";

        try {
            //Obtenemos tu conexión exitosa
            con = Conexion.getConexion();
            
            //Preparamos la consulta para evitar Inyección SQL
            ps = con.prepareStatement(sql);
            ps.setString(1, curpUsuario);
            ps.setString(2, password);

            // Ejecutamos
            rs = ps.executeQuery();

            //Si encontró coincidencia, llenamos el objeto Usuario
            if (rs.next()) {
                user = new Usuario();
                user.setIdUsu(rs.getInt("id_usu"));
                user.setNombre(rs.getString("nombre"));
                user.setUsuario(rs.getString("usuario"));
                user.setCargo(rs.getString("cargo"));
            }

        } catch (SQLException e) {
            System.out.println("Error grave en el login dentro de UsuarioDAO:");
            e.printStackTrace();
        } finally {
            //Cerramos los flujos de datos abiertos
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return user; // Si retorna null, es que el usuario o contraseña están mal
    }
}