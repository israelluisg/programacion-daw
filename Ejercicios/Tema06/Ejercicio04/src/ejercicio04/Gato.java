package ejercicio04;

/**
 *
 * Clase que representa un gato, un felino con sus propias características.
 *
 * @author israel
 */
public final class Gato extends Felino {

    /**
     * Constructor sin parámetros.
     */
    public Gato() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Gato(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve el sonido del gato.
     *
     * @return sonido del gato.
     */
    @Override
    public String obtenerSonido() {
        return "maullido";
    }

    /**
     * Método que devuelve la alimentación del gato.
     *
     * @return alimentación del gato.
     */
    @Override
    public String obtenerAlimentacion() {
        return "ratones";
    }

    /**
     * Método que devuelve el hábitat del gato.
     *
     * @return hábitat del gato.
     */
    @Override
    public String obtenerHabitat() {
        return "doméstico";
    }

    /**
     * Método que devuelve el nombre científico del gato.
     *
     * @return nombre científico del gato.
     */
    @Override
    public String obtenerNombreCientifico() {
        return "Felis silvestris catus";
    }

    /**
     * Método que devuelve los datos y las características del gato.
     *
     * @return cadena con los datos y las características del gato.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
