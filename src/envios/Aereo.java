package envios;

public class Aereo extends Envio {

    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        double tarifaBase = 5000;
        double recargoKg = 4000;
        return (getDistancia() * tarifaBase) + (getPeso() * recargoKg);
    }
}

