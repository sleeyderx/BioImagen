package bioimagen.modelo;

public class Estudio {

	private int idEstudio;
	private String nombreEstudio;
	private String ramaEstudio;
	private double costoEstudio;
	private String codigoFijo;

	public Estudio() {
	}

	public Estudio(int idEstudio, String nombreEstudio, String ramaEstudio, double costoEstudio) {
		this.idEstudio = idEstudio;
		this.nombreEstudio = nombreEstudio;
		this.ramaEstudio = ramaEstudio;
		this.costoEstudio = costoEstudio;
	}

	public int getIdEstudio() {
		return idEstudio;
	}

	public void setIdEstudio(int idEstudio) {
		this.idEstudio = idEstudio;
	}

	public String getNombreEstudio() {
		return nombreEstudio;
	}

	public void setNombreEstudio(String nombreEstudio) {
		this.nombreEstudio = nombreEstudio;
	}

	public String getRamaEstudio() {
		return ramaEstudio;
	}

	public void setRamaEstudio(String ramaEstudio) {
		this.ramaEstudio = ramaEstudio;
	}

	public double getCostoEstudio() {
		return costoEstudio;
	}

	public void setCostoEstudio(double costoEstudio) {
		this.costoEstudio = costoEstudio;
	}

	public String getCodigoFijo() {
		return codigoFijo;
	}

	public void setCodigoFijo(String codigoFijo) {
		this.codigoFijo = codigoFijo;
	}
}
