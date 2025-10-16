package envios;

public class Maritimo extends Envio {

    public Maritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        double tarifaBase = 800;
        double recargoKg = 1000;
        return (getDistancia() * tarifaBase) + (getPeso() * recargoKg);
    }
}


