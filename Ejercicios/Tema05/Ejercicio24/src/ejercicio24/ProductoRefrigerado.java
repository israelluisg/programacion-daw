package ejercicio24;

/**
 *
 * Clase que representa un producto refrigerado con su código de supervisión
 * alimentaria.
 *
 * @author israel
 */
public class ProductoRefrigerado extends Producto {

    // Atributos
    private String codigoOrganismo;

    /**
     * Constructor sin parámetros.
     */
    public ProductoRefrigerado() {
        super();
        codigoOrganismo = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param fechaCaducidad fecha de caducidad del producto refrigerado.
     * @param numeroLote número de lote del producto refrigerado.
     * @param codigoOrganismo código del organismo de supervisión alimentaria
     * del producto refrigerado.
     */
    public ProductoRefrigerado(String fechaCaducidad, String numeroLote,
            String codigoOrganismo) {

        super(fechaCaducidad, numeroLote);
        this.codigoOrganismo = codigoOrganismo;
    }

    // Getters y Setters
    /**
     * Método que devuelve el código del organismo de supervisión alimentaria
     * del producto refrigerado.
     *
     * @return código del organismo de supervisión alimentaria del producto
     * refrigerado.
     */
    public String getCodigoOrganismo() {
        return codigoOrganismo;
    }

    /**
     * Método que establece el código del organismo de supervisión alimentaria
     * del producto refrigerado.
     *
     * @param codigoOrganismo nuevo código del organismo de supervisión
     * alimentaria del producto refrigerado.
     */
    public void setCodigoOrganismo(String codigoOrganismo) {
        this.codigoOrganismo = codigoOrganismo;
    }

    /**
     * Método que devuelve los datos del producto refrigerado.
     *
     * @return cadena con los datos del producto refrigerado.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nCódigo del organismo de supervisión alimentaria: " + codigoOrganismo;
    }
}
