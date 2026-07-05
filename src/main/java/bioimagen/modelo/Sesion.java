package bioimagen.modelo;

public class Sesion {
    // Variables estáticas que guardarán los datos del usuario en memoria
    private static int idUsuario;
    private static String usuarioLogin;
    private static String nombreCompleto;
    private static String cargo;

    // Método para registrar los datos cuando pasen el Login con éxito
    public static void conectarUsuario(int id, String usuario, String nombre, String puesto) {
        idUsuario = id;
        usuarioLogin = usuario;
        nombreCompleto = nombre;
        cargo = puesto;
    }

    // Método para limpiar los datos al cerrar sesión
    public static void cerrarSesion() {
        idUsuario = 0;
        usuarioLogin = null;
        nombreCompleto = null;
        cargo = null;
    }

    // Getters globales para recuperar la información en cualquier ventana
    public static int getIdUsuario() { return idUsuario; }
    public static String getUsuarioLogin() { return usuarioLogin; }
    public static String getNombreCompleto() { return nombreCompleto; }
    public static String getCargo() { return cargo; }
}