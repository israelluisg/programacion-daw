package ejercicio06;

/**
 *
 * @author alumno
 */
public class Test {
    
    public static void mostrarMetodos(Transformable objeto, String frase) {
        System.out.println(objeto.concatenarTodo());
        System.out.println(objeto.obtenerIniciales());
        objeto.contarVocales();
        System.out.println(objeto.obtenerCadenaMasLarga());
        System.out.println(objeto.buscarCadena(frase));
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Libro libro = new Libro("Titulo1", "Autor1", "Género1");
        Persona persona = new Persona("Nombre1", "Apellidos1", "Alias1");
        
        System.out.println("--- Métodos de libro ---");
        System.out.println(libro.concatenarTodo());
        System.out.println(libro.obtenerIniciales());
        libro.contarVocales();
        System.out.println(libro.obtenerCadenaMasLarga());
        System.out.println(libro.buscarCadena("Nombre1"));
        
        System.out.println("\n--- Métodos de persona ---");
        System.out.println(persona.concatenarTodo());
        System.out.println(persona.obtenerIniciales());
        persona.contarVocales();
        System.out.println(persona.obtenerCadenaMasLarga());
        System.out.println(persona.buscarCadena("pru"));
        
        // Creo los objetos mediante polimorfismo
        Transformable libro2 = new Libro("Titulo2", "Autor2", "Género2");
        Transformable persona2 = new Persona("Nombre2", "Apellidos2", "Alias2");
        
        System.out.println("\n=== Métodos utilizando el polimorfismo ====");
        
        System.out.println("--- Métodos de libro ---");
        mostrarMetodos(libro2, "Pruebas de libro2");
        
        System.out.println("\n--- Métodos de libro ---");
        mostrarMetodos(persona2, "Apellidos2");

    }
}