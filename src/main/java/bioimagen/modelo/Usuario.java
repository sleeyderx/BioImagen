package bioimagen.modelo;

import java.sql.Timestamp;

public class Usuario {
    private int idUsu;
    private String nombre; //aqui nombre de la persona
    private String usuario; //aquí guardamos el CURP
    private String password; //contrasena
    private Timestamp fecha;
    private String cargo; //cargo de la persona

    // Constructor vacío
    public Usuario() {}

    // Getters y Setters
    public int getIdUsu() { return idUsu; }
    public void setIdUsu(int idUsu) { this.idUsu = idUsu; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
}