package espe.Alquiler.crud.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la agencia de alquiler de vehículos
 * Contiene las listas de vehículos y alquileres
 */
public class Agencia {
    private List<Vehiculo> inventario;
    private List<Alquiler> historialAlquileres;

    public Agencia() {
        this.inventario = new ArrayList<>();
        this.historialAlquileres = new ArrayList<>();
        inicializarInventario();
    }

    /**
     * Inicializa el inventario con vehículos de ejemplo
     */
    private void inicializarInventario() {
        inventario.add(new Coche("AQC123", "Chevrolet", "Spark", 35.5, 4));
        inventario.add(new Coche("XYZ987", "Kia", "Rio", 35.0, 4));
        inventario.add(new Motocicleta("MOT466", "Yamaha", "R17", 30.0, 200));
        inventario.add(new Coche("ABC789", "Toyota", "Corolla", 45.0, 4));
        inventario.add(new Motocicleta("MOT555", "Honda", "CBR600", 40.0, 600));
    }

    public List<Vehiculo> getInventario() {
        return inventario;
    }

    public List<Alquiler> getHistorialAlquileres() {
        return historialAlquileres;
    }

    /**
     * Registra un nuevo alquiler
     */
    public Alquiler registrarAlquiler(String clienteNombre, String clienteDocumento,
                                      String placaVehiculo, int dias) {
        // Buscar vehículo por placa
        Vehiculo vehiculo = null;
        for (Vehiculo v : inventario) {
            if (v.getPlaca().equalsIgnoreCase(placaVehiculo)) {
                vehiculo = v;
                break;
            }
        }

        if (vehiculo == null) {
            throw new IllegalArgumentException("Vehículo no encontrado: " + placaVehiculo);
        }

        Alquiler alquiler = new Alquiler(clienteNombre, clienteDocumento, vehiculo, dias);
        historialAlquileres.add(alquiler);
        return alquiler;
    }

    /**
     * Obtiene las placas de los vehículos para el JComboBox
     */
    public List<String> getPlacasVehiculos() {
        List<String> placas = new ArrayList<>();
        for (Vehiculo v : inventario) {
            placas.add(v.getPlaca() + " - " + v.getMarca() + " " + v.getModelo());
        }
        return placas;
    }

    /**
     * Busca vehículo por índice en la lista
     */
    public Vehiculo getVehiculoPorIndice(int index) {
        if (index >= 0 && index < inventario.size()) {
            return inventario.get(index);
        }
        return null;
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        inventario.add(vehiculo);
    }
}

