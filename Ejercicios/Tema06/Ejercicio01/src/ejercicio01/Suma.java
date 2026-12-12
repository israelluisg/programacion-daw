package ejercicio01;

/**
 *
 * Clase que representa una operación de suma con un número y un sumando.
 *
 * @author israel
 */
public class Suma extends Calculadora {

    // Atributos
    private int sumando;

    /**
     * Constructor sin parámetros.
     */
    public Suma() {
        super();
        sumando = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param sumando sumando de la operación.
     * @param numero número de la calculadora.
     */
    public Suma(int sumando, int numero) {
        super(numero);
        this.sumando = sumando;
    }

    // Getters y Setters
    /**
     * Método que devuelve el sumando de la operación.
     *
     * @return sumando de la operación.
     */
    public int getSumando() {
        return sumando;
    }

    /**
     * Método que establece el sumando de la operación.
     *
     * @param sumando nuevo sumando de la operación.
     */
    public void setSumando(int sumando) {
        this.sumando = sumando;
    }

    // Otros métodos
    /**
     * Método que calcula la suma del número y el sumando y muestra el
     * resultado por pantalla.
     */
    @Override
    public void realizarOperacion() {
        System.out.println("La suma de " + getNumero() + " y " 
                + sumando + " es: " + (getNumero() + sumando));
    }
    
    /**
     * Método que devuelve los datos de la suma.
     *
     * @return cadena con los datos de la suma.
     */
    @Override
    public String toString() {
        return super.toString() + " y el sumando es: " + sumando;
    }

}
