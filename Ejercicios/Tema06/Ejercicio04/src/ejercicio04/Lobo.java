package ejercicio04;

/**
 *
 * Clase que representa un lobo, un cánido con sus propias características.
 *
 * @author israel
 */
public final class Lobo extends Canido {

    /**
     * Constructor sin parámetros.
     */
    public Lobo() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Lobo(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve el sonido del lobo.
     *
     * @return sonido del lobo.
     */
    @Override
    public String obtenerSonido() {
        return "aullido";
    }

    /**
     * Método que devuelve el hábitat del lobo.
     *
     * @return hábitat del lobo.
     */
    @Override
    public String obtenerHabitat() {
        return "bosque";
    }

    /**
     * Método que devuelve el nombre científico del lobo.
     *
     * @return nombre científico del lobo.
     */
    @Override
    public String obtenerNombreCientifico() {
        return "Canis lupus";
    }

    /**
     * Método que devuelve los datos y las características del lobo.
     *
     * @return cadena con los datos y las características del lobo.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
