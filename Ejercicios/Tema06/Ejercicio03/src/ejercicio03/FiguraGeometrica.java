package ejercicio03;

/**
 *
 * Clase abstracta que representa una figura geométrica con un color y
 * métodos para calcular su área y su perímetro.
 *
 * @author israel
 */
public abstract class FiguraGeometrica {

    // Atributos
    private String color;

    /**
     * Constructor sin parámetros.
     */
    public FiguraGeometrica() {
        color = "";
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     */
    public FiguraGeometrica(String color) {
        this.color = color;
    }

    // Getters y Setters
    /**
     * Método que devuelve el color de la figura.
     *
     * @return color de la figura.
     */
    public String getColor() {
        return color;
    }

    /**
     * Método que establece el color de la figura.
     *
     * @param color nuevo color de la figura.
     */
    public void setColor(String color) {
        this.color = color;
    }

    // Otros métodos
    /**
     * Método abstracto que permite calcular el área de la figura.
     *
     * @return área en centímetros cuadrados.
     */
    public abstract double calcularArea();

    /**
     * Método abstracto que permite calcular el perímetro de la figura.
     *
     * @return perímetro en centímetros.
     */
    public abstract double calcularPerimetro();

    /**
     * Método que devuelve los datos de la figura.
     *
     * @return cadena con el color de la figura.
     */
    @Override
    public String toString() {
        return "Color: " + color;
    }
}
