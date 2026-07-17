package bioimagen.modelo;

import java.util.Date;
import java.util.List;

public class Ticket {

	private int idTicket;
	private String folio;
	private String nombrePaciente;
	private Date fechaHoy;
	private Date fechaNacimiento;
	private int pesoPaciente;
	private String doctorRemitente;
	private double totalPagar;
	private String curp;
	private String metodoPago;
	private int idUsuarioRegistro;
	private String telefono;

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	// Una lista interna para amarrar todos sus estudios del "carrito" en memoria
	private List<TicketDetalle> detalles;

	// Constructor vacío
	public Ticket() {
	}

	// Getters y Setters
	public int getIdTicket() {
		return idTicket;
	}

	public void setIdTicket(int idTicket) {
		this.idTicket = idTicket;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getNombrePaciente() {
		return nombrePaciente;
	}

	public void setNombrePaciente(String nombrePaciente) {
		this.nombrePaciente = nombrePaciente;
	}

	public Date getFechaHoy() {
		return fechaHoy;
	}

	public void setFechaHoy(Date fechaHoy) {
		this.fechaHoy = fechaHoy;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public int getPesoPaciente() {
		return pesoPaciente;
	}

	public void setPesoPaciente(int pesoPaciente) {
		this.pesoPaciente = pesoPaciente;
	}

	public String getDoctorRemitente() {
		return doctorRemitente;
	}

	public void setDoctorRemitente(String doctorRemitente) {
		this.doctorRemitente = doctorRemitente;
	}

	public double getTotalPagar() {
		return totalPagar;
	}

	public void setTotalPagar(double totalPagar) {
		this.totalPagar = totalPagar;
	}

	public List<TicketDetalle> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<TicketDetalle> detalles) {
		this.detalles = detalles;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}

	public String getMetodoPago() {
		return this.metodoPago;
	}

	public int getIdUsuarioRegistro() {
		return idUsuarioRegistro;
	}

	public void setIdUsuarioRegistro(int idUsuarioRegistro) {
		this.idUsuarioRegistro = idUsuarioRegistro;
	}
}
