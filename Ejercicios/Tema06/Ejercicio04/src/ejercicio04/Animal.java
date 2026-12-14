package ejercicio04;

/**
 *
 * @author israel
 */
public abstract class Animal {
    // Atributos
    private String nombre;
    private int edad;
    private double peso;
    
    public Animal() {
        nombre = "";
        edad = 0;
        peso = 0.0;
    }

    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }
    
    // Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    // Otros métodos
    
    public abstract String obtenerSonido();

    public abstract String obtenerAlimentacion();

    public abstract String obtenerHabitat();

    public abstract String obtenerNombreCientifico();
    
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nEdad: " + edad + " años"
                + "\nPeso: " + peso + "kg";
    }
    
}
