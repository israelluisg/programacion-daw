package ejercicio01;

/**
 *
 * Clase que representa una operación de multiplicación con un número y un
 * multiplicador.
 *
 * @author israel
 */
public class Multiplicacion extends Calculadora {

    // Atributos
    private int multiplicador;

    /**
     * Constructor sin parámetros.
     */
    public Multiplicacion() {
        super();
        multiplicador = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param numero número de la calculadora.
     * @param multiplicador multiplicador de la operación.
     */
    public Multiplicacion(int numero, int multiplicador) {
        super(numero);
        this.multiplicador = multiplicador;
    }

    // Getters y Setters
    /**
     * Método que devuelve el multiplicador de la operación.
     *
     * @return multiplicador de la operación.
     */
    public int getMultiplicador() {
        return multiplicador;
    }

    /**
     * Método que establece el multiplicador de la operación.
     *
     * @param multiplicador nuevo multiplicador de la operación.
     */
    public void setMultiplicador(int multiplicador) {
        this.multiplicador = multiplicador;
    }

    // Otros métodos
    /**
     * Método que calcula la multiplicación del número y el multiplicador y
     * muestra el resultado por pantalla.
     */
    @Override
    public void realizarOperacion() {
        System.out.println("La multiplicación de " + getNumero() + " y "
                + multiplicador + " es: " + (getNumero() * multiplicador));
    }

    /**
     * Método que devuelve los datos de la multiplicación.
     *
     * @return cadena con los datos de la multiplicación.
     */
    @Override
    public String toString() {
        return super.toString() + " y el multiplicador es: " + multiplicador;
    }

}
