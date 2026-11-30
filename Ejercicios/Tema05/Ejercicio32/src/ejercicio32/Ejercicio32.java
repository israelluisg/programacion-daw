package ejercicio32;

/**
 *
 * @author israel
 */
public class Ejercicio32 {
    
    public static int suma(int numero1, int numero2) {
        if (numero2 == 0) {
            return 0;
        } else {
            System.out.println("Suma de " + numero1 + " + " + numero2 + " = " + (numero1 + numero2));
            return 1 + suma(numero1, numero2 - 1);
        }
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int numero1 = 3;
        int numero2 = 4;
        
        suma(numero1, numero2);
        
    }
}