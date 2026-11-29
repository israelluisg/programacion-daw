package ejercicio24;

/**
 *
 * Clase que representa un producto con su fecha de caducidad y número de lote.
 *
 * @author israel
 */
public class Producto {

    // Atributos
    private String fechaCaducidad;
    private String numeroLote;

    /**
     * Constructor sin parámetros.
     */
    public Producto() {
        fechaCaducidad = "";
        numeroLote = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param fechaCaducidad fecha de caducidad del producto.
     * @param numeroLote número de lote del producto.
     */
    public Producto(String fechaCaducidad, String numeroLote) {
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }

    // Getters y Setters
    /**
     * Método que devuelve la fecha de caducidad del producto.
     *
     * @return fecha de caducidad del producto.
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * Método que devuelve el número de lote del producto.
     *
     * @return número de lote del producto.
     */
    public String getNumeroLote() {
        return numeroLote;
    }

    /**
     * Método que establece la fecha de caducidad del producto.
     *
     * @param fechaCaducidad nueva fecha de caducidad del producto.
     */
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * Método que establece el número de lote del producto.
     *
     * @param numeroLote nuevo número de lote del producto.
     */
    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    /**
     * Método que devuelve los datos del producto.
     *
     * @return cadena con los datos del producto.
     */
    @Override
    public String toString() {
        return "Fecha de caducidad: " + fechaCaducidad
                + "\nNúmero de lote: " + numeroLote;
    }
}
