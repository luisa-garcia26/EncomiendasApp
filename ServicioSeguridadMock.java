package logica.rest;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/seguridad")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServicioSeguridadMock {

    @POST
    @Path("/login")
    public String login(@QueryParam("usuario") String usuario, @QueryParam("clave") String clave) {
        if ("admin".equals(usuario) && "1234".equals(clave)) {
            return "Acceso concedido";
        }
        return "Acceso denegado";
    }
}
