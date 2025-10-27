package logica.rest;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Path("/vendedores")
@Produces(MediaType.APPLICATION_JSON)
public class ServicioVendedoresMock {

    @GET
    public List<String> obtenerVendedores() {
        return Arrays.asList("Carlos", "Luisa", "María", "Andrés");
    }

    @GET
    @Path("/{id}")
    public String obtenerVendedorPorId(@PathParam("id") int id) {
        List<String> vendedores = Arrays.asList("Carlos", "Luisa", "María", "Andrés");
        if (id >= 0 && id < vendedores.size()) {
            return vendedores.get(id);
        }
        return "Vendedor no encontrado";
    }
}
