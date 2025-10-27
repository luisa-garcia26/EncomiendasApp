package logica.rest;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Path("/registro")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServicioRegistroMock {

    private static List<String> usuarios = new ArrayList<>();

    @POST
    public String registrarUsuario(String nombre) {
        usuarios.add(nombre);
        return "Usuario registrado: " + nombre;
    }

    @GET
    public List<String> listarUsuarios() {
        return usuarios;
    }
}
