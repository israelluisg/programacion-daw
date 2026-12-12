package ejercicio01;

/**
 *
 * Programa que crea objetos de las clases Suma, Multiplicacion y Potencia,
 * realiza sus operaciones y las prueba de nuevo mediante polimorfismo.
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos de las subclases y realizo sus operaciones
        Suma suma = new Suma(3, 6);
        suma.realizarOperacion();
        
        Multiplicacion multiplicacion = new Multiplicacion(3, 6);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia(3, 6);
        potencia.realizarOperacion();
        
        // Utilizo el polimorfismo para crear los objetos y realizar sus operaciones
        
        Calculadora calculadora;
        
        calculadora = new Suma(2, 2);
        calculadora.realizarOperacion();
        
        calculadora = new Multiplicacion(3, 6);
        calculadora.realizarOperacion();
        
        calculadora = new Potencia(3, 6);
        calculadora.realizarOperacion();
    }
}