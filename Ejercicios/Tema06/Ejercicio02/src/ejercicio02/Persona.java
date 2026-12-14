package ejercicio02;

/**
 *
 * @author israel
 */
public abstract class Persona {
    // Atributos
    private String nombre;
    
    /**
     * Constructor por defecto
     */
    public Persona() {
        nombre = "";
    }
    
    /**
     * Constructor parametrizado
     * @param nombre asigna un valor a nombre
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    // Getters y Setters
    /**
     * 
     * @return valor de nombre
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * 
     * @param nombre asigna un valor a nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    // Otros métodos
    public abstract String saludar();
    
    @Override
    public String toString() {
        return "Nombre: " + nombre;
    }
}
