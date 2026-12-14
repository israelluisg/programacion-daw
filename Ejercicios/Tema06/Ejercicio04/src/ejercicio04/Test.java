package ejercicio04;

/**
 *
 * Programa que crea objetos de las clases Perro, Lobo, Leon y Gato, muestra
 * sus características y prueba sus métodos de nuevo mediante polimorfismo.
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos de cada subclase
        Perro perro = new Perro("Perro", 3, 30.2);
        Lobo lobo = new Lobo("Lobo", 6, 40.6);
        Leon leon = new Leon("León", 12, 80);
        Gato gato = new Gato("Gato", 2, 3.1);

        // Muestro las características de cada animal
        System.out.println("--- Características del perro ---");
        System.out.println(perro);

        System.out.println("\n--- Características del lobo ---");
        System.out.println(lobo);

        System.out.println("\n--- Características del león ---");
        System.out.println(leon);

        System.out.println("\n--- Características del gato ---");
        System.out.println(gato);

        // Creo los objetos de tipo Animal
        Animal perro2 = new Perro("Perro", 3, 30.2);
        Animal lobo2 = new Lobo("Lobo", 6, 40.6);
        Animal leon2 = new Leon("León", 12, 80);
        Animal gato2 = new Gato("Gato", 2, 3.1);

        // Muestro las características mediante polimorfismo
        System.out.println("\n=== Características mediante polimorfismo ===");
        System.out.println("\n--- Características del perro ---");
        System.out.println(perro2);

        System.out.println("\n--- Características del lobo ---");
        System.out.println(lobo2);

        System.out.println("\n--- Características del león ---");
        System.out.println(leon2);

        System.out.println("\n--- Características del gato ---");
        System.out.println(gato2);
    }
}
