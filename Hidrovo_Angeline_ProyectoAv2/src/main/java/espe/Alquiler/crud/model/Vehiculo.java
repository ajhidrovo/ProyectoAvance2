package espe.Alquiler.crud.model;
/**
 * Clase padre abstracta Vehículo en el sistema De Alquiler
 * Contiene los atributos y métodos comunes a todos los vehículos
 */
public abstract class Vehiculo implements Factura {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;
    private static int contadorVehiculos = 0;

    /**
     * Constructor por defecto
     */
    public Vehiculo() {
        contadorVehiculos++;
    }

    /**
     * Constructor parametrizado
     */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        setPrecioDia(precioDia);
        contadorVehiculos++;
    }

    // Getters y Setters existentes
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public double getPrecioDia() {
        return precioDia;
    }
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }
    public void setPrecioDia(double precioDia) throws IllegalArgumentException {
        if (precioDia < 0) {
            throw new IllegalArgumentException("El precio por día debe ser mayor a 0");
        }
        this.precioDia = precioDia;
    }

    /**
     * Implementación del método de la interfaz Factura
     */
    @Override
    public double calcularCostoTotal(int dias) throws IllegalArgumentException {
        if (dias <= 0) {
            throw new IllegalArgumentException("El número de días debe ser mayor a 0");
        }
        return precioDia * dias;
    }

    /**
     * Método abstracto para obtener información detallada
     */
    public abstract String getInfoDetallada();

    @Override
    public String toString() {
        return getInfoDetallada();
    }
}
