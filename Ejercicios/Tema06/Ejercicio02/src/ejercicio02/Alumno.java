package ejercicio02;

/**
 *
 * @author israel
 */
public final class Alumno extends Persona {
    // Atributos
    private String grupo;
    
    public Alumno() {
        super();
        grupo = "";
    }
    
    public Alumno(String nombre, String grupo) {
        super(nombre);
        this.grupo = grupo;
    }
    
    
    // Getters y Setters
    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    // Otros métodos
    @Override
    public String saludar() {
        return "Hola, soy el alumno " + getNombre() 
                + " y estoy en el grupo de " + grupo;
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nGrupo: " + grupo;
    }
    
    
}
