package ejercicio01;

/**
 *
 * Clase abstracta que representa una calculadora con un número y un método
 * para realizar operaciones.
 *
 * @author israel
 */
public abstract class Calculadora {

    // Atributos
    private int numero;

    /**
     * Constructor sin parámetros.
     */
    public Calculadora() {
        numero = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param numero número de la calculadora.
     */
    public Calculadora(int numero) {
        this.numero = numero;
    }

    // Getters y Setters
    /**
     * Método que devuelve el número de la calculadora.
     *
     * @return número de la calculadora.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Método que establece el número de la calculadora.
     *
     * @param numero nuevo número de la calculadora.
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    // Otros métodos
    /**
     * Método abstracto que permite realizar una operación sobre el número.
     */
    public abstract void realizarOperacion();

    /**
     * Método que devuelve el número de la calculadora.
     *
     * @return cadena con el número de la calculadora.
     */
    @Override
    public String toString() {
        return "El número es: " + numero;
    }
}
