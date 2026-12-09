package ejercicio01;

/**
 *
 * @author israel
 */
public class Suma extends Calculadora {

    // Atributos
    private int sumando;

    public Suma() {
        super();
        sumando = 0;
    }

    public Suma(int sumando, int numero) {
        super(numero);
        this.sumando = sumando;
    }

    // Getters y Setters
    public int getSumando() {
        return sumando;
    }

    public void setSumando(int sumando) {
        this.sumando = sumando;
    }

    // Otros métodos
    @Override
    public void realizarOperacion() {
        System.out.println("La suma de " + getNumero() + " y " 
                + sumando + " es: " + (getNumero() + sumando));
    }
    
    @Override
    public String toString() {
        return super.toString() + "y el sumando es " + sumando;
    }

}
