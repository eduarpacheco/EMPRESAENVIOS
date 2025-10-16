package envios;

public class Terrestre extends Envio {

    public Terrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        double tarifaBase = 1500;
        double recargoKg = 2000;
        return (getDistancia() * tarifaBase) + (getPeso() * recargoKg);
    }
}

