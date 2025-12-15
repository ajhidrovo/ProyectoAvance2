package espe.Alquiler.crud.model;

/**
 * Clase hija motocicleta extiende la clase Vehiculo añadiendo características de motocicleta
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta() {
        super();
    }

    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
        super(placa, marca, modelo, precioDia);
        setCilindrada(cilindrada);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) throws IllegalArgumentException {
        if (cilindrada <= 0 || cilindrada > 40000) {
            throw new IllegalArgumentException("La cilindrada debe estar entre 1 y 40000 cc");
        }
        this.cilindrada = cilindrada;
    }

    /**
     * Implementación del método abstracto getInfoDetallada()
     */
    @Override
    public String getInfoDetallada() {
        return "Motocicleta - Placa: " + getPlaca() +
                ", Marca: " + getMarca() +
                ", Modelo: " + getModelo() +
                ", Cilindrada: " + cilindrada + "cc" +
                ", Precio/día: $" + getPrecioDia();
    }
}