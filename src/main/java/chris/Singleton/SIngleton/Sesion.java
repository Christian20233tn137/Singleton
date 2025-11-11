package chris.Singleton.SIngleton;

public class Sesion {

    private static Sesion instanciaUnica;
    private String usuario;

    private Sesion(String usuario) {
        this.usuario = usuario;
    }

    public static Sesion iniciarSesion(String usuario) {
        if (instanciaUnica == null) {
            instanciaUnica = new Sesion(usuario);
        } else {
            System.out.println("Ya existe sesión activa con: " + instanciaUnica.usuario);
        }
        return instanciaUnica;
    }

    public static Sesion getInstancia() {
        return instanciaUnica;
    }

    public static void cerrarSesion() {
        if (instanciaUnica != null) {
            System.out.println("Cerrando sesión de: " + instanciaUnica.usuario);
            instanciaUnica = null;
        } else {
            System.out.println("No hay sesión activa.");
        }
    }

    public String getUsuario() {
        return usuario;
    }
}