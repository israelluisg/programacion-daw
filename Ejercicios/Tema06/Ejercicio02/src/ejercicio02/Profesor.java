package ejercicio02;

/**
 *
 * Clase que representa un profesor con un nombre y una especialidad.
 *
 * @author israel
 */
public final class Profesor extends Persona {
    // Atributos
    private String especialidad;

    /**
     * Constructor sin parámetros.
     */
    public Profesor() {
        super();
        especialidad = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del profesor.
     * @param especialidad especialidad del profesor.
     */
    public Profesor(String nombre, String especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }

    // Getters y Setters
    /**
     * Método que devuelve la especialidad del profesor.
     *
     * @return especialidad del profesor.
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Método que establece la especialidad del profesor.
     *
     * @param especialidad nueva especialidad del profesor.
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Otros métodos
    /**
     * Método que devuelve el saludo del profesor.
     *
     * @return cadena con el saludo del profesor.
     */
    @Override
    public String saludar() {
        return "Hola, soy el profesor " + getNombre()
                + " y soy de la especialidad de " + especialidad;
    }

    /**
     * Método que devuelve los datos del profesor.
     *
     * @return cadena con el nombre y la especialidad del profesor.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nEspecialidad: " + especialidad;
    }
}
