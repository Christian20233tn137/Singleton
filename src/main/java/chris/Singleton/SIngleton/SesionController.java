package chris.Singleton.SIngleton;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/sesion")
@CrossOrigin(origins = "http://localhost:5173") 
public class SesionController {

    @PostMapping("/login")
    public String iniciarSesion(@RequestParam String usuario) {
        Sesion actual = Sesion.getInstancia();
        if (actual == null) {
            Sesion.iniciarSesion(usuario);
            System.out.println("Sesión iniciada para: " + usuario);
            return "Sesión iniciada para: " + usuario;
        } else {
            return "Ya existe una sesión activa con el usuario: " + actual.getUsuario();
        }
    }

    @GetMapping("/user")
    public String mostrarUsuarioActivo() {
        Sesion actual = Sesion.getInstancia();
        if (actual != null) {
            return "Usuario activo: " + actual.getUsuario();
        } else {
            return "No hay usuario conectado.";
        }
    }
    
    @PostMapping("/cerrar")
    public String cerrarSesion() {
        Sesion actual = Sesion.getInstancia();
        if (actual != null) {
            String usuario = actual.getUsuario();
            Sesion.cerrarSesion();
            return "Sesión cerrada para: " + usuario;
        } else {
            return "No hay sesión activa para cerrar.";
        }
    }
    
    
}
