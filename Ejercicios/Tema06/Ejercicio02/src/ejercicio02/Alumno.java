package ejercicio02;

/**
 *
 * Clase que representa un alumno con un nombre y un grupo.
 *
 * @author israel
 */
public final class Alumno extends Persona {
    // Atributos
    private String grupo;

    /**
     * Constructor sin parámetros.
     */
    public Alumno() {
        super();
        grupo = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del alumno.
     * @param grupo grupo del alumno.
     */
    public Alumno(String nombre, String grupo) {
        super(nombre);
        this.grupo = grupo;
    }

    // Getters y Setters
    /**
     * Método que devuelve el grupo del alumno.
     *
     * @return grupo del alumno.
     */
    public String getGrupo() {
        return grupo;
    }

    /**
     * Método que establece el grupo del alumno.
     *
     * @param grupo nuevo grupo del alumno.
     */
    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    // Otros métodos
    /**
     * Método que devuelve el saludo del alumno.
     *
     * @return cadena con el saludo del alumno.
     */
    @Override
    public String saludar() {
        return "Hola, soy el alumno " + getNombre()
                + " y estoy en el grupo de " + grupo;
    }

    /**
     * Método que devuelve los datos del alumno.
     *
     * @return cadena con el nombre y el grupo del alumno.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nGrupo: " + grupo;
    }
}
