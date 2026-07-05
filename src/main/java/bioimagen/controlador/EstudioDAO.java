package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import bioimagen.modelo.Estudio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudioDAO {

	String cadenaSqlConsulta;
	String sqlInsertarPrecio;
	String sqlInsertarEst;
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	boolean actualizado = false;
	boolean insertado;

	public List<Estudio> listarEstudios() {

		List<Estudio> lista = new ArrayList<>();

		// !!! MODIFICADO: Agregamos codigo_fijo al SELECT !!!
		cadenaSqlConsulta = "SELECT id_estudio, nombre_estudio, rama_estudio, costo_estudio, codigo_fijo FROM estudios";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(cadenaSqlConsulta);
			rs = ps.executeQuery();

			while (rs.next()) { // Recorremos todas las filas que devolvió SQL Server
				Estudio est = new Estudio();
				est.setIdEstudio(rs.getInt("id_estudio"));
				est.setNombreEstudio(rs.getString("nombre_estudio"));
				est.setRamaEstudio(rs.getString("rama_estudio"));
				est.setCostoEstudio(rs.getDouble("costo_estudio"));

				// !!! NUEVO: Recuperamos el código fijo de la BD !!!
				est.setCodigoFijo(rs.getString("codigo_fijo"));

				// Lo agregamos a nuestra lista
				lista.add(est);
			}

		} catch (SQLException e) {
			System.out.println("Error al listar los estudios en EstudioDAO:");
			e.printStackTrace();
		} finally {
			// Cerramos flujos de datos de forma segura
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

	public boolean actualizarCosto(int idEstudio, double nuevoCosto) {

		sqlInsertarPrecio = "UPDATE estudios SET costo_estudio = ? WHERE id_estudio = ?";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlInsertarPrecio);
			ps.setDouble(1, nuevoCosto);
			ps.setInt(2, idEstudio);

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas > 0) {
				actualizado = true;
			}

		} catch (SQLException e) {
			System.out.println("Error al actualizar el costo en EstudioDAO:");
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

		return actualizado;
	}

	public boolean insertarEstudio(Estudio est) {

		insertado = false;

		sqlInsertarEst = "INSERT INTO estudios (nombre_estudio, rama_estudio, costo_estudio) VALUES (?, ?, ?)";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sqlInsertarEst);
			ps.setString(1, est.getNombreEstudio());
			ps.setString(2, est.getRamaEstudio());
			ps.setDouble(3, est.getCostoEstudio());

			int filasAfectadas = ps.executeUpdate();
			if (filasAfectadas > 0) {
				insertado = true;
			}
		} catch (SQLException e) {
			System.out.println("Error al insertar estudio en EstudioDAO:");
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
		return insertado;
	}
}
