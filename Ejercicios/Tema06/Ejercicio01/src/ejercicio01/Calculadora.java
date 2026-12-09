package ejercicio01;

/**
 *
 * @author israel
 */
public abstract class Calculadora {

    // Atributos
    private int numero;

    public Calculadora() {
        numero = 0;
    }

    public Calculadora(int numero) {
        this.numero = numero;
    }

    // Getters y Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    // Otros métodos
    public abstract void realizarOperacion();

    @Override
    public String toString() {
        return "El número es: " + numero;
    }
}
