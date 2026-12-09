package ejercicio01;

/**
 *
 * @author israel
 */
public class Potencia extends Calculadora {

    // Atributos
    private int exponente;

    public Potencia() {
        super();
        exponente = 0;
    }

    public Potencia(int exponente, int numero) {
        super(numero);
        this.exponente = exponente;
    }

    // Getters y Setters
    public int getExplonente() {
        return exponente;
    }

    public void setExplonente(int exponente) {
        this.exponente = exponente;
    }

    // Otros métodos
    @Override
    public void realizarOperacion() {
        System.out.println("La potencia de " + getNumero() + " elevado a " 
                + exponente + " es: " + (Math.pow(getNumero(), exponente)));
    }
    
    @Override
    public String toString() {
        return super.toString() + "y el exponente es " + exponente;
    }

}
