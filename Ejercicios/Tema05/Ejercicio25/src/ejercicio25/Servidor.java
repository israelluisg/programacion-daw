package ejercicio25;

/**
 *
 * Clase que representa un servidor con el tamaño del monitor y los modelos de
 * teclado y ratón.
 *
 * @author israel
 */
public class Servidor extends Ordenador {

    // Atributos
    private double tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    /**
     * Constructor sin parámetros.
     */
    public Servidor() {
        super();
        tamanioMonitor = 0.0;
        modeloTeclado = "";
        modeloRaton = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param memoriaRam cantidad de memoria RAM del servidor.
     * @param capacidadDiscoDuro capacidad del disco duro del servidor.
     * @param modeloProcesador modelo del procesador del servidor.
     * @param modeloGrafica modelo de la tarjeta gráfica del servidor.
     * @param precio precio del servidor.
     * @param tamanioMonitor tamaño del monitor del servidor.
     * @param modeloTeclado modelo del teclado del servidor.
     * @param modeloRaton modelo del ratón del servidor.
     */
    public Servidor(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica,
            double precio, double tamanioMonitor, String modeloTeclado, String modeloRaton) {

        super(memoriaRam, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }

    // Getters y Setters
    /**
     * Método que devuelve el tamaño del monitor del servidor.
     *
     * @return tamaño del monitor del servidor.
     */
    public double getTamanioMonitor() {
        return tamanioMonitor;
    }

    /**
     * Método que devuelve el modelo del teclado del servidor.
     *
     * @return modelo del teclado del servidor.
     */
    public String getModeloTeclado() {
        return modeloTeclado;
    }

    /**
     * Método que devuelve el modelo del ratón del servidor.
     *
     * @return modelo del ratón del servidor.
     */
    public String getModeloRaton() {
        return modeloRaton;
    }

    /**
     * Método que establece el tamaño del monitor del servidor.
     *
     * @param tamanioMonitor nuevo tamaño del monitor del servidor.
     */
    public void setTamanioMonitor(double tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }

    /**
     * Método que establece el modelo del teclado del servidor.
     *
     * @param modeloTeclado nuevo modelo del teclado del servidor.
     */
    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }

    /**
     * Método que establece el modelo del ratón del servidor.
     *
     * @param modeloRaton nuevo modelo del ratón del servidor.
     */
    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }

    /**
     * Método que devuelve los datos del servidor.
     *
     * @return cadena con los datos del servidor.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nTamaño del monitor: " + tamanioMonitor + " pulgadas"
                + "\nTeclado: " + modeloTeclado
                + "\nRatón: " + modeloRaton;
    }
}
