package ejercicio04;

/**
 *
 * Clase abstracta que representa un felino.
 *
 * @author israel
 */
public abstract class Felino extends Animal {

    /**
     * Constructor sin parámetros.
     */
    public Felino() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Felino(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve los datos y las características del felino.
     *
     * @return cadena con los datos y las características del felino.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
