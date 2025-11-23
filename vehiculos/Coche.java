package vehiculos;

public class Coche extends Vehiculo {
    private int numPuertas;
    private boolean esElectrico;

    public Coche(String marca, String modelo, double precioPorHora, int numPuertas, boolean esElectrico) {
        super(marca, modelo, precioPorHora);
        this.numPuertas = numPuertas;
        this.esElectrico = esElectrico;
    }

    @Override
    public double calcularPrecioAlquiler(int horas) {
        double total = super.calcularPrecioAlquiler(horas);
        if (esElectrico) {
            total *= 0.9; // 10% de descuento
        }
        return total;
    }

    @Override
    public String descripcion() {
        return super.descripcion() + ", Puertas: " + numPuertas + ", Eléctrico: " + esElectrico;
    }
}
