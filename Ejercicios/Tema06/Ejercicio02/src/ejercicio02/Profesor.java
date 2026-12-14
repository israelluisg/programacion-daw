package ejercicio02;

/**
 *
 * @author israel
 */
public final class Profesor extends Persona {
    // Atributos
    private String especialidad;
    
    public Profesor() {
        super();
        especialidad = "";
    }
    
    public Profesor(String nombre, String especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }
    
    
    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Otros métodos
    @Override
    public String saludar() {
        return "Hola, soy el profesor " + getNombre() 
                + " y soy de la especialidad de " + especialidad;
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nEspecialidad: " + especialidad;
    }
    
    
}
