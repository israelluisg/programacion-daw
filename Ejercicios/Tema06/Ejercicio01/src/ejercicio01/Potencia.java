package ejercicio01;

/**
 *
 * Clase que representa una operación de potencia con un número y un exponente.
 *
 * @author israel
 */
public class Potencia extends Calculadora {

    // Atributos
    private int exponente;

    /**
     * Constructor sin parámetros.
     */
    public Potencia() {
        super();
        exponente = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param exponente exponente de la operación.
     * @param numero número de la calculadora.
     */
    public Potencia(int exponente, int numero) {
        super(numero);
        this.exponente = exponente;
    }

    // Getters y Setters
    /**
     * Método que devuelve el exponente de la operación.
     *
     * @return exponente de la operación.
     */
    public int getExponente() {
        return exponente;
    }

    /**
     * Método que establece el exponente de la operación.
     *
     * @param exponente nuevo exponente de la operación.
     */
    public void setExponente(int exponente) {
        this.exponente = exponente;
    }

    // Otros métodos
    /**
     * Método que calcula la potencia del número elevado al exponente y muestra
     * el resultado por pantalla.
     */
    @Override
    public void realizarOperacion() {
        System.out.println("La potencia de " + getNumero() + " elevado a " 
                + exponente + " es: " + (Math.pow(getNumero(), exponente)));
    }
    
    /**
     * Método que devuelve los datos de la potencia.
     *
     * @return cadena con los datos de la potencia.
     */
    @Override
    public String toString() {
        return super.toString() + " y el exponente es: " + exponente;
    }

}
