package ejercicio04;

/**
 *
 * Clase abstracta que representa un animal con un nombre, una edad y un peso,
 * y métodos para obtener sus características.
 *
 * @author israel
 */
public abstract class Animal {

    // Atributos
    private String nombre;
    private int edad;
    private double peso;

    /**
     * Constructor sin parámetros.
     */
    public Animal() {
        nombre = "";
        edad = 0;
        peso = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre del animal.
     * @param edad edad del animal en años.
     * @param peso peso del animal en kilogramos.
     */
    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    // Getters y Setters
    /**
     * Método que devuelve el nombre del animal.
     *
     * @return nombre del animal.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método que devuelve la edad del animal.
     *
     * @return edad del animal en años.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Método que devuelve el peso del animal.
     *
     * @return peso del animal en kilogramos.
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Método que establece el nombre del animal.
     *
     * @param nombre nuevo nombre del animal.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Método que establece la edad del animal.
     *
     * @param edad nueva edad del animal en años.
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Método que establece el peso del animal.
     *
     * @param peso nuevo peso del animal en kilogramos.
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    // Otros métodos
    /**
     * Método abstracto que devuelve el sonido del animal.
     *
     * @return sonido del animal.
     */
    public abstract String obtenerSonido();

    /**
     * Método abstracto que devuelve la alimentación del animal.
     *
     * @return alimentación del animal.
     */
    public abstract String obtenerAlimentacion();

    /**
     * Método abstracto que devuelve el hábitat del animal.
     *
     * @return hábitat del animal.
     */
    public abstract String obtenerHabitat();

    /**
     * Método abstracto que devuelve el nombre científico del animal.
     *
     * @return nombre científico del animal.
     */
    public abstract String obtenerNombreCientifico();

    /**
     * Método que devuelve los datos y las características del animal.
     *
     * @return cadena con los datos y las características del animal.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nEdad: " + edad + " años"
                + "\nPeso: " + peso + " kg"
                + "\nSonido: " + obtenerSonido()
                + "\nAlimentación: " + obtenerAlimentacion()
                + "\nHábitat: " + obtenerHabitat()
                + "\nNombre científico: " + obtenerNombreCientifico();
    }
}
