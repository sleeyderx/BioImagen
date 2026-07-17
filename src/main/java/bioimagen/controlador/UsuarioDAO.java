package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import bioimagen.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

	private Connection con = null;
        private PreparedStatement ps = null;
        private ResultSet rs = null;
        private Usuario user = null;
	private String sqlUsuarios;
   
    public Usuario login(String curpUsuario, String password) {
        sqlUsuarios = "SELECT id_usu, nombre, usuario, cargo FROM usuarios WHERE usuario = ? AND password = ?";

        try {
            con = Conexion.getConexion();
            
            
            ps = con.prepareStatement(sqlUsuarios);
            ps.setString(1, curpUsuario);
            ps.setString(2, password);

            rs = ps.executeQuery();// Ejecutamos

            
            if (rs.next()) {//Si encontró coincidencia, llenamos el objeto Usuario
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

            try {//Cerramos los flujos de datos abiertos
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