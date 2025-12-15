package espe.Alquiler.crud.model;

/**
 * Interfaz para elementos facturables en el sistema
 */
public interface Factura {
    /**
     * Calcula el costo total del servicio
     * @param dias Número de días del servicio
     * @return Costo total calculado
     */
    double calcularCostoTotal(int dias);
}