package ejercicio04;

/**
 *
 * Clase abstracta que representa un cánido con alimentación carnívora.
 *
 * @author israel
 */
public abstract class Canido extends Animal {

    /**
     * Constructor sin parámetros.
     */
    public Canido() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Canido(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    // Otros métodos
    /**
     * Método que devuelve la alimentación del cánido.
     *
     * @return alimentación del cánido.
     */
    @Override
    public String obtenerAlimentacion() {
        return "carnívora";
    }

    /**
     * Método que devuelve los datos y las características del cánido.
     *
     * @return cadena con los datos y las características del cánido.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
