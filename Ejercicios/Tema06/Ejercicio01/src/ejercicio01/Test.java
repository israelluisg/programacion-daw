package ejercicio01;

/**
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de los objetos de las subclases
        Suma suma = new Suma(3, 6);
        suma.realizarOperacion();
        
        Multiplicar multiplicacion = new Multiplicar(3, 6);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia(3, 6);
        potencia.realizarOperacion();
        
        // Aplicamos polimorfismo
        
        Calculadora calculadora;
        
        calculadora = new Suma(2, 2);
        calculadora.realizarOperacion();
        
        calculadora = new Multiplicar(3, 6);
        calculadora.realizarOperacion();
        
        calculadora = new Potencia(3, 6);
        calculadora.realizarOperacion();
    }
}