package logica.ejb;

import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateless;

@Stateless
public class ServicioCatalogoMock {

    private List<String> muebles;

    public ServicioCatalogoMock() {
        muebles = new ArrayList<>();
        muebles.add("Silla");
        muebles.add("Mesa");
        muebles.add("Sofá");
    }

    public List<String> listarMuebles() {
        return muebles;
    }

    public void agregarMueble(String mueble) {
        muebles.add(mueble);
    }

    public void eliminarMueble(String mueble) {
        muebles.remove(mueble);
    }
}
