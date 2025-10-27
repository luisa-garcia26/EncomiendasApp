package logica.rest;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Path("/carrito")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServicioCarritoMock {

    private static List<String> carrito = new ArrayList<>();

    @GET
    public List<String> obtenerCarrito() {
        return carrito;
    }

    @POST
    public String agregarProducto(String producto) {
        carrito.add(producto);
        return "Producto agregado: " + producto;
    }

    @DELETE
    public String vaciarCarrito() {
        carrito.clear();
        return "Carrito vaciado";
    }
}
