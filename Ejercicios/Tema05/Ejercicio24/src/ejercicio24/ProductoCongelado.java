package ejercicio24;

/**
 *
 * Clase que representa un producto congelado con su temperatura de congelación
 * recomendada.
 *
 * @author israel
 */
public class ProductoCongelado extends Producto {

    // Atributos
    private double temperaturaCongelacion;

    /**
     * Constructor sin parámetros.
     */
    public ProductoCongelado() {
        super();
        temperaturaCongelacion = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param fechaCaducidad fecha de caducidad del producto congelado.
     * @param numeroLote número de lote del producto congelado.
     * @param temperaturaCongelacion temperatura de congelación recomendada del
     * producto congelado.
     */
    public ProductoCongelado(String fechaCaducidad, String numeroLote,
            double temperaturaCongelacion) {

        super(fechaCaducidad, numeroLote);
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    // Getters y Setters
    /**
     * Método que devuelve la temperatura de congelación recomendada del
     * producto congelado.
     *
     * @return temperatura de congelación recomendada del producto congelado.
     */
    public double getTemperaturaCongelacion() {
        return temperaturaCongelacion;
    }

    /**
     * Método que establece la temperatura de congelación recomendada del
     * producto congelado.
     *
     * @param temperaturaCongelacion nueva temperatura de congelación
     * recomendada del producto congelado.
     */
    public void setTemperaturaCongelacion(double temperaturaCongelacion) {
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    /**
     * Método que devuelve los datos del producto congelado.
     *
     * @return cadena con los datos del producto congelado.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nTemperatura de congelación recomendada: " + temperaturaCongelacion + " °C";
    }
}
