package bioimagen.modelo;

public class TicketDetalle {

	private int idDetalle;
	private int idTicket;
	private int idEstudio;
	private int idUsuario; // Este guardará el ID del médico/asistente (tu id_usu de la BD)
	private double precioCongelado;
	private String estatus;
	private String codigoEstudio;

	// Constructor vacío
	public TicketDetalle() {
	}

	// Getters y Setters
	public int getIdDetalle() {
		return idDetalle;
	}

	public void setIdDetalle(int idDetalle) {
		this.idDetalle = idDetalle;
	}

	public int getIdTicket() {
		return idTicket;
	}

	public void setIdTicket(int idTicket) {
		this.idTicket = idTicket;
	}

	public int getIdEstudio() {
		return idEstudio;
	}

	public void setIdEstudio(int idEstudio) {
		this.idEstudio = idEstudio;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public double getPrecioCongelado() {
		return precioCongelado;
	}

	public void setPrecioCongelado(double precioCongelado) {
		this.precioCongelado = precioCongelado;
	}

	public void setCodigoEstudio(String codigoEstudio) {
		this.codigoEstudio = codigoEstudio;
	}

	public String getCodigoEstudio() {
		return this.codigoEstudio;
	}
}
