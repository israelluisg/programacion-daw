package ejercicio25;

/**
 *
 * Clase que representa un ordenador con sus características y precio.
 *
 * @author israel
 */
public class Ordenador {

    // Atributos
    private int memoriaRam;
    private int capacidadDiscoDuro;
    private String modeloProcesador;
    private String modeloGrafica;
    private double precio;

    /**
     * Constructor sin parámetros.
     */
    public Ordenador() {
        memoriaRam = 0;
        capacidadDiscoDuro = 0;
        modeloProcesador = "";
        modeloGrafica = "";
        precio = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param memoriaRam cantidad de memoria RAM del ordenador.
     * @param capacidadDiscoDuro capacidad del disco duro del ordenador.
     * @param modeloProcesador modelo del procesador del ordenador.
     * @param modeloGrafica modelo de la tarjeta gráfica del ordenador.
     * @param precio precio del ordenador.
     */
    public Ordenador(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica, double precio) {
        this.memoriaRam = memoriaRam;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.modeloProcesador = modeloProcesador;
        this.modeloGrafica = modeloGrafica;
        this.precio = precio;
    }

    // Getters y Setters
    /**
     * Método que devuelve la cantidad de memoria RAM del ordenador.
     *
     * @return cantidad de memoria RAM del ordenador.
     */
    public int getMemoriaRam() {
        return memoriaRam;
    }

    /**
     * Método que devuelve la capacidad del disco duro del ordenador.
     *
     * @return capacidad del disco duro del ordenador.
     */
    public int getCapacidadDiscoDuro() {
        return capacidadDiscoDuro;
    }

    /**
     * Método que devuelve el modelo del procesador del ordenador.
     *
     * @return modelo del procesador del ordenador.
     */
    public String getModeloProcesador() {
        return modeloProcesador;
    }

    /**
     * Método que devuelve el modelo de la tarjeta gráfica del ordenador.
     *
     * @return modelo de la tarjeta gráfica del ordenador.
     */
    public String getModeloGrafica() {
        return modeloGrafica;
    }

    /**
     * Método que devuelve el precio del ordenador.
     *
     * @return precio del ordenador.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Método que establece la cantidad de memoria RAM del ordenador.
     *
     * @param memoriaRam nueva cantidad de memoria RAM del ordenador.
     */
    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    /**
     * Método que establece la capacidad del disco duro del ordenador.
     *
     * @param capacidadDiscoDuro nueva capacidad del disco duro del ordenador.
     */
    public void setCapacidadDiscoDuro(int capacidadDiscoDuro) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }

    /**
     * Método que establece el modelo del procesador del ordenador.
     *
     * @param modeloProcesador nuevo modelo del procesador del ordenador.
     */
    public void setModeloProcesador(String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }

    /**
     * Método que establece el modelo de la tarjeta gráfica del ordenador.
     *
     * @param modeloGrafica nuevo modelo de la tarjeta gráfica del ordenador.
     */
    public void setModeloGrafica(String modeloGrafica) {
        this.modeloGrafica = modeloGrafica;
    }

    /**
     * Método que establece el precio del ordenador.
     *
     * @param precio nuevo precio del ordenador.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Método que devuelve los datos del ordenador.
     *
     * @return cadena con los datos del ordenador.
     */
    @Override
    public String toString() {
        return "Memoria RAM: " + memoriaRam + " GB"
                + "\nCapacidad del disco duro: " + capacidadDiscoDuro + " GB"
                + "\nModelo del procesador: " + modeloProcesador
                + "\nModelo de la gráfica: " + modeloGrafica
                + "\nPrecio: " + precio + " €";
    }
}
