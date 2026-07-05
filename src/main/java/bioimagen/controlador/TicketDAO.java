package bioimagen.controlador;

import bioimagen.conexion.Conexion;
import bioimagen.modelo.Ticket;
import bioimagen.modelo.TicketDetalle;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TicketDAO {

	/**
	 * Guarda una venta completa (Maestro-Detalle) usando una transacción
	 * para asegurar que no se guarden datos incompletos.
	 *
	 * @param ticket Objeto maestro que contiene la lista de sus detalles
	 * adentro.
	 * @return true si se guardó todo con éxito, false si hubo algún error.
	 */
	public boolean guardarVenta(bioimagen.modelo.Ticket ticket) {
		Connection con = null;
		PreparedStatement psFolio = null;
		PreparedStatement psTicket = null;
		PreparedStatement psDetalle = null;
		ResultSet rsFolio = null;
		ResultSet rsKey = null;
		boolean exito = false;

		String sqlTicket = "INSERT INTO tickets (folio, nombre_paciente, curp, fecha_hoy, fecha_nacimiento, peso_paciente, doctor_remitente, total_pagar, metodo_pago) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
		// Quitamos el '0' y ponemos las columnas exactas de tu imagen
		String sqlDetalle = "INSERT INTO ticket_detalles (id_ticket, id_estudio, id_usuario, precio_congelado, estatus, codigo_estudio) VALUES (?, ?, ?, ?, 'Pendiente', ?)";

		try {
			con = bioimagen.conexion.Conexion.getConexion();
			con.setAutoCommit(false); // Iniciamos transacción segura

			// =========================================================================
			// GENERACIÓN AUTOMÁTICA DEL FOLIO CONSECUTIVO (FOLIO-00001, 00002...)
			// =========================================================================
			String sqlContar = "SELECT COUNT(*) + 1 FROM tickets";
			psFolio = con.prepareStatement(sqlContar);
			rsFolio = psFolio.executeQuery();

			String siguienteFolio = "FOLIO-00001"; // Por si es el primerísimo registro
			if (rsFolio.next()) {
				int siguienteNumero = rsFolio.getInt(1);
				// Formatea el número para que siempre tenga 5 dígitos rellenos de ceros (ej: FOLIO-00005)
				siguienteFolio = "FOLIO-" + String.format("%05d", siguienteNumero);
			}

			// Seteamos el nuevo folio generado dentro del objeto original 
			// para que regrese al botón y se pueda imprimir en el JOptionPane
			ticket.setFolio(siguienteFolio);

			// =========================================================================
			// 1. REGISTRAR TICKET MAESTRO
			// =========================================================================
			psTicket = con.prepareStatement(sqlTicket, Statement.RETURN_GENERATED_KEYS);
			psTicket.setString(1, ticket.getFolio());
			psTicket.setString(2, ticket.getNombrePaciente());
			psTicket.setString(3, ticket.getCurp()); // Va la CURP u opcional vacío
			psTicket.setTimestamp(4, new java.sql.Timestamp(ticket.getFechaHoy().getTime()));

// !!! ESTAS SON LAS COLUMNAS QUE RECLAMABA LA BD !!!
			psTicket.setDate(5, new java.sql.Date(ticket.getFechaNacimiento().getTime()));
			psTicket.setInt(6, ticket.getPesoPaciente());
			psTicket.setString(7, ticket.getDoctorRemitente());
			psTicket.setDouble(8, ticket.getTotalPagar());
			psTicket.setString(9, ticket.getMetodoPago());

			int filasTicket = psTicket.executeUpdate();

			int idTicketGenerado = 0;
			if (filasTicket > 0) {
				rsKey = psTicket.getGeneratedKeys();
				if (rsKey.next()) {
					idTicketGenerado = rsKey.getInt(1);
				}
			}

			// =========================================================================
			// 2. REGISTRAR DETALLES DEL TICKET
			// =========================================================================
			if (idTicketGenerado > 0 && ticket.getDetalles() != null && !ticket.getDetalles().isEmpty()) {
				psDetalle = con.prepareStatement(sqlDetalle);

				for (bioimagen.modelo.TicketDetalle detalle : ticket.getDetalles()) {
					psDetalle.setInt(1, idTicketGenerado);
					psDetalle.setInt(2, detalle.getIdEstudio());
					psDetalle.setInt(3, detalle.getIdUsuario());

					// !!! NUEVO: Le pasamos el precio real congelado que viene desde tu carrito !!!
					psDetalle.setDouble(4, detalle.getPrecioCongelado());

					// El código del estudio pasa a ser el parámetro número 5
					psDetalle.setString(5, detalle.getCodigoEstudio());

					psDetalle.addBatch();
				}

				int[] resultadosDetalles = psDetalle.executeBatch();

				if (resultadosDetalles.length > 0) {
					exito = true;
				}
			}

			if (exito) {
				con.commit(); // Todo chido, guardamos todo en SQL
			} else {
				con.rollback();
			}

		} catch (SQLException e) {
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
			}
			System.out.println("Error al guardar la venta completa en TicketDAO:");
			e.printStackTrace();
		} finally {
			try {
				if (rsFolio != null) {
					rsFolio.close();
				}
				if (psFolio != null) {
					psFolio.close();
				}
				if (rsKey != null) {
					rsKey.close();
				}
				if (psTicket != null) {
					psTicket.close();
				}
				if (psDetalle != null) {
					psDetalle.close();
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

	public java.util.List<String[]> listarPersonalMedico() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		java.util.List<String[]> lista = new java.util.ArrayList<>();

		// SQL corregido con tus columnas reales y filtros exactos en minúsculas
		String sql = "SELECT id_usu, nombre FROM usuarios WHERE nombre != 'Administrador Principal' ORDER BY nombre DESC";

		try {
			con = Conexion.getConexion();
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				String[] usuario = new String[2];
				usuario[0] = String.valueOf(rs.getInt("id_usu")); // Guardamos id_usu
				usuario[1] = rs.getString("nombre");              // Guardamos el nombre real
				lista.add(usuario);
			}
		} catch (SQLException e) {
			System.out.println("Error al listar personal médico en TicketDAO:");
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
}
