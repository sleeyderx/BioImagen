package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudiosPendientesDAO {

		private Connection con = null;
		private PreparedStatement ps = null;
		private ResultSet rs = null;
		private boolean exito;
		private int filas;
		private String sqlActualizaEstatus;
		private String sqlObtenerEstudios;

	public List<String[]> obtenerEstudiosFiltrados(String usuarioLogueado, String terminoBusqueda) {
		
		List<String[]> lista = new ArrayList<>();
		sqlObtenerEstudios = "";

		if (usuarioLogueado.equalsIgnoreCase("admin")) {// El usuario logueado es el ADMIN
		
			if (terminoBusqueda == null || terminoBusqueda.trim().isEmpty() || terminoBusqueda.equalsIgnoreCase("admin")) {
				 
				sqlObtenerEstudios = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "
					+ "FROM ticket_detalles td "// El admin no escribió nada o escribió admin ve absolutamente todo
					+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
					+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
					+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
					+ "ORDER BY t.folio DESC";
			} else {
				
				sqlObtenerEstudios = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "
					+ "FROM ticket_detalles td "// El admin escribió la CURP de alguien
					+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
					+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
					+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
					+ "WHERE u.usuario = ? "
					+ "ORDER BY t.folio DESC";
			}
		} else {
			
			sqlObtenerEstudios = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "//Es un usuario
				+ "FROM ticket_detalles td "
				+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
				+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
				+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
				+ "WHERE u.usuario = ? AND td.estatus = 'Pendiente' "
				+ "ORDER BY t.folio DESC";
		}

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlObtenerEstudios);

			if (usuarioLogueado.equalsIgnoreCase("admin")) {
				if (terminoBusqueda != null && !terminoBusqueda.trim().isEmpty() && !terminoBusqueda.equalsIgnoreCase("admin")) {
					ps.setString(1, terminoBusqueda);
				}
			} else {
				
				ps.setString(1, usuarioLogueado);// El usuario busca por su propia CURP
			}

			rs = ps.executeQuery();

			while (rs.next()) {
				String[] fila = new String[7]; 
				fila[0] = String.valueOf(rs.getInt("id_detalle"));
				fila[1] = rs.getString("folio");
				fila[2] = rs.getString("nombre_paciente");
				fila[3] = rs.getString("nombre_estudio");
				fila[4] = rs.getString("rama_estudio");
				fila[5] = rs.getString("asignado_a");
				fila[6] = rs.getString("estatus"); 
				lista.add(fila);
			}
		} catch (SQLException e) {
			System.out.println("Error al obtener estudios filtrados:");
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
				if (ps != null) {
					ps.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
		return lista;
	}

	public boolean actualizarEstatusConObservaciones(int idDetalle, String observaciones) {
		
		 exito = false;

		sqlActualizaEstatus = "UPDATE ticket_detalles SET estatus = 'Realizado', observaciones = ? WHERE id_detalle = ?";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlActualizaEstatus);
			ps.setString(1, observaciones);
			ps.setInt(2, idDetalle);

			 filas = ps.executeUpdate();
			if (filas > 0) {
				exito = true;
			}
		} catch (SQLException e) {
			System.out.println("Error al actualizar estatus y observaciones:");
			e.printStackTrace();
		} finally {
			try {
				if (ps != null) {
					ps.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
		return exito;
	}

}
