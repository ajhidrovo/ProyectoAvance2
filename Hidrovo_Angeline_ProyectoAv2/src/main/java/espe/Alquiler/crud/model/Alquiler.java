package espe.Alquiler.crud.model;

import java.time.LocalDate;

/**
 * Clase que representa un alquiler de vehículo
 */
public class Alquiler {
    private String id;
    private String clienteNombre;
    private String clienteDocumento;
    private Vehiculo vehiculo;
    private int dias;
    private LocalDate fechaAlquiler;
    private double costoTotal;

    public Alquiler(String clienteNombre, String clienteDocumento, Vehiculo vehiculo, int dias) {
        this.id = "ALQ-" + System.currentTimeMillis();
        this.clienteNombre = clienteNombre;
        this.clienteDocumento = clienteDocumento;
        this.vehiculo = vehiculo;
        this.dias = dias;
        this.fechaAlquiler = LocalDate.now();
        this.costoTotal = vehiculo.calcularCostoTotal(dias);
    }

    // Getters
    public String getId() { return id; }
    public String getClienteNombre() { return clienteNombre; }
    public String getClienteDocumento() { return clienteDocumento; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public int getDias() { return dias; }
    public LocalDate getFechaAlquiler() { return fechaAlquiler; }
    public double getCostoTotal() { return costoTotal; }

    @Override
    public String toString() {
        return "Alquiler #" + id + " - " + clienteNombre + " - " + vehiculo.getPlaca() +
                " - " + dias + " días - $" + costoTotal;
    }
}