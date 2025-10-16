package envios;

import java.util.ArrayList;

public class GestorEnvios {
    private ArrayList<Envio> listaEnvios = new ArrayList<>();

    public void agregarEnvio(Envio envio) {
        listaEnvios.add(envio);
    }

    public boolean eliminarEnvio(String codigo) {
        return listaEnvios.removeIf(e -> e.getCodigo().equalsIgnoreCase(codigo));
    }

    public ArrayList<Envio> getListaEnvios() {
        return listaEnvios;
    }
}

