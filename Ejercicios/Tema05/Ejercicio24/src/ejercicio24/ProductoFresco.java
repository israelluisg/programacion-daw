package ejercicio24;

/**
 *
 * Clase que representa un producto fresco con su fecha de envasado y país de
 * origen.
 *
 * @author israel
 */
public class ProductoFresco extends Producto {

    // Atributos
    private String fechaEnvasado;
    private String paisOrigen;

    /**
     * Constructor sin parámetros.
     */
    public ProductoFresco() {
        super();
        fechaEnvasado = "";
        paisOrigen = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param fechaCaducidad fecha de caducidad del producto fresco.
     * @param numeroLote número de lote del producto fresco.
     * @param fechaEnvasado fecha de envasado del producto fresco.
     * @param paisOrigen país de origen del producto fresco.
     */
    public ProductoFresco(String fechaCaducidad, String numeroLote,
            String fechaEnvasado, String paisOrigen) {

        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    // Getters y Setters
    /**
     * Método que devuelve la fecha de envasado del producto fresco.
     *
     * @return fecha de envasado del producto fresco.
     */
    public String getFechaEnvasado() {
        return fechaEnvasado;
    }

    /**
     * Método que devuelve el país de origen del producto fresco.
     *
     * @return país de origen del producto fresco.
     */
    public String getPaisOrigen() {
        return paisOrigen;
    }

    /**
     * Método que establece la fecha de envasado del producto fresco.
     *
     * @param fechaEnvasado nueva fecha de envasado del producto fresco.
     */
    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    /**
     * Método que establece el país de origen del producto fresco.
     *
     * @param paisOrigen nuevo país de origen del producto fresco.
     */
    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    /**
     * Método que devuelve los datos del producto fresco.
     *
     * @return cadena con los datos del producto fresco.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nFecha de envasado: " + fechaEnvasado
                + "\nPaís de origen: " + paisOrigen;
    }
}
