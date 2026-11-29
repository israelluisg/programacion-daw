package ejercicio25;

/**
 *
 * Clase que representa un portátil con su marca, tamaño de pantalla y peso.
 *
 * @author israel
 */
public class Portatil extends Ordenador {

    // Atributos
    private String marca;
    private double tamanioPantalla;
    private double peso;

    /**
     * Constructor sin parámetros.
     */
    public Portatil() {
        super();
        marca = "";
        tamanioPantalla = 0.0;
        peso = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param memoriaRam cantidad de memoria RAM del portátil.
     * @param capacidadDiscoDuro capacidad del disco duro del portátil.
     * @param modeloProcesador modelo del procesador del portátil.
     * @param modeloGrafica modelo de la tarjeta gráfica del portátil.
     * @param precio precio del portátil.
     * @param marca marca del portátil.
     * @param tamanioPantalla tamaño de la pantalla del portátil.
     * @param peso peso del portátil.
     */
    public Portatil(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica,
            double precio, String marca, double tamanioPantalla, double peso) {

        super(memoriaRam, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }

    // Getters y Setters
    /**
     * Método que devuelve la marca del portátil.
     *
     * @return marca del portátil.
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Método que devuelve el tamaño de la pantalla del portátil.
     *
     * @return tamaño de la pantalla del portátil.
     */
    public double getTamanioPantalla() {
        return tamanioPantalla;
    }

    /**
     * Método que devuelve el peso del portátil.
     *
     * @return peso del portátil.
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Método que establece la marca del portátil.
     *
     * @param marca nueva marca del portátil.
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Método que establece el tamaño de la pantalla del portátil.
     *
     * @param tamanioPantalla nuevo tamaño de la pantalla del portátil.
     */
    public void setTamanioPantalla(double tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    /**
     * Método que establece el peso del portátil.
     *
     * @param peso nuevo peso del portátil.
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Método que devuelve los datos del portátil.
     *
     * @return cadena con los datos del portátil.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nMarca: " + marca
                + "\nTamaño de la pantalla: " + tamanioPantalla + " pulgadas"
                + "\nPeso: " + peso + " kg";
    }
}
