package ejercicio04;

/**
 *
 * Clase que representa un león, un felino con sus propias características.
 *
 * @author israel
 */
public final class Leon extends Felino {

    /**
     * Constructor sin parámetros.
     */
    public Leon() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Leon(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve el sonido del león.
     *
     * @return sonido del león.
     */
    @Override
    public String obtenerSonido() {
        return "rugido";
    }

    /**
     * Método que devuelve la alimentación del león.
     *
     * @return alimentación del león.
     */
    @Override
    public String obtenerAlimentacion() {
        return "carnívora";
    }

    /**
     * Método que devuelve el hábitat del león.
     *
     * @return hábitat del león.
     */
    @Override
    public String obtenerHabitat() {
        return "sabana";
    }

    /**
     * Método que devuelve el nombre científico del león.
     *
     * @return nombre científico del león.
     */
    @Override
    public String obtenerNombreCientifico() {
        return "Panthera leo";
    }

    /**
     * Método que devuelve los datos y las características del león.
     *
     * @return cadena con los datos y las características del león.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
