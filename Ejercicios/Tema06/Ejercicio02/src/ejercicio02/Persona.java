package ejercicio02;

/**
 *
 * Clase abstracta que representa una persona con un nombre y un método
 * para saludar.
 *
 * @author israel
 */
public abstract class Persona {
    // Atributos
    private String nombre;

    /**
     * Constructor sin parámetros.
     */
    public Persona() {
        nombre = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre de la persona.
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    // Getters y Setters
    /**
     * Método que devuelve el nombre de la persona.
     *
     * @return nombre de la persona.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método que establece el nombre de la persona.
     *
     * @param nombre nuevo nombre de la persona.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Otros métodos
    /**
     * Método abstracto que devuelve el saludo de la persona.
     *
     * @return cadena con el saludo de la persona.
     */
    public abstract String saludar();

    /**
     * Método que devuelve los datos de la persona.
     *
     * @return cadena con el nombre de la persona.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre;
    }
}
