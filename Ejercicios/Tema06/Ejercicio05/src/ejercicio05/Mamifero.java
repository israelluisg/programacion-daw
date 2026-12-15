package ejercicio05;

/**
 *
 * @author israel
 */
public class Mamifero {
    // Atributos
    private String nombre;
    private String sexo;
    private String color;
    private int edad;
    
    public Mamifero() {
        nombre = "";
        sexo = "";
        color = "";
        edad = 0;
    }
    
    public Mamifero(String nombre, String sexo, String color, int edad) {
        this.nombre = nombre;
        this.sexo = sexo;
        this.color = color;
        this.edad = edad;
    }
    
    // Getters y Setters

    public String getNombre() {
        return nombre;
    }
    
    public String getSexo() {
        return sexo;
    }
    
    public String getColor() {
        return color;
    }

    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    public void setColor(String color) {
        this.color = color;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nSexo: " + sexo
                + "\nColor: " + color
                + "\nEdad: " + edad;
    }
    
}
