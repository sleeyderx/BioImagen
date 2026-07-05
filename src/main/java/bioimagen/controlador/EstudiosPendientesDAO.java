package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudiosPendientesDAO {

	public List<String[]> obtenerEstudiosFiltrados(String usuarioLogueado, String terminoBusqueda) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<String[]> lista = new ArrayList<>();
		String sql = "";

		// El usuario logueado es el ADMIN
		if (usuarioLogueado.equalsIgnoreCase("admin")) {
			if (terminoBusqueda == null || terminoBusqueda.trim().isEmpty() || terminoBusqueda.equalsIgnoreCase("admin")) {
				// El admin no escribió nada (o escribió admin): Ve absolutamente todo de todo el mundo (Pendientes y Realizados)
				sql = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "
					+ "FROM ticket_detalles td "
					+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
					+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
					+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
					+ "ORDER BY t.folio DESC";
			} else {
				// El admin escribió la CURP de alguien: Ve todo (Pendientes y Realizados) de ese usuario en específico
				sql = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "
					+ "FROM ticket_detalles td "
					+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
					+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
					+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
					+ "WHERE u.usuario = ? "
					+ "ORDER BY t.folio DESC";
			}
		} else {
			//Es un usuario . Solo ve sus propios estudios con estatus 'Pendiente'
			sql = "SELECT td.id_detalle, t.folio, t.nombre_paciente, e.nombre_estudio, e.rama_estudio, u.nombre AS asignado_a, td.estatus "
				+ "FROM ticket_detalles td "
				+ "INNER JOIN tickets t ON td.id_ticket = t.id_ticket "
				+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
				+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
				+ "WHERE u.usuario = ? AND td.estatus = 'Pendiente' "
				+ "ORDER BY t.folio DESC";
		}

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sql);

			if (usuarioLogueado.equalsIgnoreCase("admin")) {
				if (terminoBusqueda != null && !terminoBusqueda.trim().isEmpty() && !terminoBusqueda.equalsIgnoreCase("admin")) {
					ps.setString(1, terminoBusqueda);
				}
			} else {
				// El usuario mortal busca por su propia CURP
				ps.setString(1, usuarioLogueado);
			}

			rs = ps.executeQuery();

			while (rs.next()) {
				String[] fila = new String[7]; // Cambiamos a 7 columnas para meter el Estatus al final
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
		Connection con = null;
		PreparedStatement ps = null;
		boolean exito = false;

		String sql = "UPDATE ticket_detalles SET estatus = 'Realizado', observaciones = ? WHERE id_detalle = ?";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sql);
			ps.setString(1, observaciones);
			ps.setInt(2, idDetalle);

			int filas = ps.executeUpdate();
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
