package ejercicio01;

/**
 *
 * @author israel
 */
public class Multiplicar extends Calculadora {

    // Atributos
    private int multiplicador;

    public Multiplicar() {
        super();
        multiplicador = 0;
    }

    public Multiplicar(int multiplciador, int numero) {
        super(numero);
        this.multiplicador = multiplciador;
    }

    // Getters y Setters
    public int getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(int multiplicador) {
        this.multiplicador = multiplicador;
    }

    // Otros métodos
    @Override
    public void realizarOperacion() {
        System.out.println("La multiplicación de " + getNumero() + " y "
                + multiplicador + " es: " + (getNumero() * multiplicador));
    }

    @Override
    public String toString() {
        return super.toString() + "y el multiplicador es " + multiplicador;
    }

}
