package ejercicio04;

/**
 *
 * Clase que representa un perro, un cánido con sus propias características.
 *
 * @author israel
 */
public final class Perro extends Canido {

    /**
     * Constructor sin parámetros.
     */
    public Perro() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Perro(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve el sonido del perro.
     *
     * @return sonido del perro.
     */
    @Override
    public String obtenerSonido() {
        return "ladrido";
    }

    /**
     * Método que devuelve el hábitat del perro.
     *
     * @return hábitat del perro.
     */
    @Override
    public String obtenerHabitat() {
        return "doméstico";
    }

    /**
     * Método que devuelve el nombre científico del perro.
     *
     * @return nombre científico del perro.
     */
    @Override
    public String obtenerNombreCientifico() {
        return "Canis lupus familiaris";
    }

    /**
     * Método que devuelve los datos y las características del perro.
     *
     * @return cadena con los datos y las características del perro.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
