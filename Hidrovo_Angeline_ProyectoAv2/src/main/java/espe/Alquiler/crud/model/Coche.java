package espe.Alquiler.crud.model;

/**
 * Clase hija coche extiende la clase Vehiculo añadiendo características de coches
 */
public class Coche extends Vehiculo {
    private int numPuertas;

    public Coche() {
        super();
    }

    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
        super(placa, marca, modelo, precioDia);
        setNumPuertas(numPuertas);
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) throws IllegalArgumentException {
        if (numPuertas <= 0 || numPuertas > 6) {
            throw new IllegalArgumentException("El número de puertas debe estar entre 1 y 6");
        }
        this.numPuertas = numPuertas;
    }

    /**
     * Implementación del método abstracto getInfoDetallada()
     */
    @Override
    public String getInfoDetallada() {
        return "Coche - Placa: " + getPlaca() +
                ", Marca: " + getMarca() +
                ", Modelo: " + getModelo() +
                ", Puertas: " + numPuertas +
                ", Precio/día: $" + getPrecioDia();
    }
}