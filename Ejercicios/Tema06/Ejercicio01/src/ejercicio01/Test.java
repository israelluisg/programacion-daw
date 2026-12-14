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
        Suma suma = new Suma(6, 3);
        suma.realizarOperacion();
        
        Multiplicacion multiplicacion = new Multiplicacion(6, 3);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia(6, 3);
        potencia.realizarOperacion();
        
        // Utilizo el polimorfismo para crear los objetos y realizar sus operaciones
        
        Calculadora calculadora;
        
        calculadora = new Suma(2, 2);
        calculadora.realizarOperacion();
        
        calculadora = new Multiplicacion(6, 3);
        calculadora.realizarOperacion();
        
        calculadora = new Potencia(6, 3);
        calculadora.realizarOperacion();
    }
}