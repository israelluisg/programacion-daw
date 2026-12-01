package ejercicio32;

/**
 *
 * Programa que suma dos números enteros mediante recursividad.
 *
 * @author israel
 */
public class Ejercicio32 {

    /**
     * Método que suma dos números mediante recursividad.
     *
     * @param numero1 primer número.
     * @param numero2 segundo número, mayor o igual que cero.
     * @return suma de los dos números.
     */
    public static int suma(int numero1, int numero2) {
        // Caso base
        if (numero2 == 0) {
            return numero1;
        } else {
            // Caso recursivo
            return 1 + suma(numero1, numero2 - 1);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int numero1 = 3;
        int numero2 = 4;

        System.out.println("Suma de " + numero1 + " + " + numero2
                + " = " + suma(numero1, numero2));

    }
}
