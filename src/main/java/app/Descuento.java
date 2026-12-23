package app;

/** Clase pequeña para practicar caja blanca (camino básico) y JUnit. */
public class Descuento {

    public double calcular(double monto, boolean esCliente) {
        if (monto <= 0) {
            return 0;
        }
        double desc = 0;
        if (monto > 100) {
            desc = 0.10;
        }
        if (esCliente) {
            desc += 0.05;
        }
        return monto * (1 - desc);
    }
}
