package ejercicio04;

/**
 *
 * @author israel
 */
public class Test {
    
    public static void mostrarCaracteristicas(Animal animal) {
        System.out.println(animal.obtenerSonido());        
        System.out.println(animal.obtenerAlimentacion());        
        System.out.println(animal.obtenerHabitat());        
        System.out.println(animal.obtenerNombreCientifico()); 
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo un objeto canido y otro felino
        Canido perro = new Canido("Perro", 3, 30.2, 
                "ladrido", "carnívora", "doméstico",
                "Canis lupus familiaris");
        Felino gato = new Felino("Gato", 2, 3.1, 
                "maullido", "ratones", "doméstico",
                "Felis silvestris catus");
        
        // Muestro sus características
        System.out.println("--- Caracerísticas del perro ---");
        System.out.println(perro.obtenerSonido());        
        System.out.println(perro.obtenerAlimentacion());        
        System.out.println(perro.obtenerHabitat());        
        System.out.println(perro.obtenerNombreCientifico()); 
        System.out.println("\n--- Características del gato ---");
        System.out.println(gato.obtenerSonido());        
        System.out.println(gato.obtenerAlimentacion());        
        System.out.println(gato.obtenerHabitat());        
        System.out.println(gato.obtenerNombreCientifico());
        
        // Creo un objeto  canido y otro felino utilizando polimorfismo
        Animal lobo = new Canido("Lobo", 6, 40.6, 
                "aullido", "carnívora", "bosque",
                "Canis lupus");
        Felino leon = new Felino("León", 12, 80, 
                "rugido", "carnívora", "sabana",
                "Panthera leo");
        
        // Muestro sus características
        System.out.println("\n--- Caracerísticas del lobo ---");
        mostrarCaracteristicas(lobo);
        System.out.println("\n--- Caracerísticas del leon ---");
        mostrarCaracteristicas(leon);
    }
}