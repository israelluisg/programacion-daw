package ejercicio02;

/**
 *
 * Programa que crea objetos de las clases Profesor y Alumno, muestra sus
 * saludos y los prueba de nuevo mediante polimorfismo.
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos de cada subclase
        Profesor profesor1 = new Profesor("Pepe", "Física");
        Alumno alumno1 = new Alumno("Antonio", "3C");

        // Llamo al método saludar en ambos objetos
        System.out.println(profesor1.saludar());
        System.out.println(alumno1.saludar());

        // Creo los objetos utilizando referencias de tipo Persona
        Persona profesor2 = new Profesor("Juan", "Matemáticas");
        Persona alumno2 = new Alumno("José", "1A");

        // Llamo al método saludar en ambos objetos
        System.out.println(profesor2.saludar());
        System.out.println(alumno2.saludar());
    }
}
