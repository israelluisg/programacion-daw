package ejercicio03;

/**
 *
 * @author israel
 */
public abstract class FiguraGeometrica {
    // Atributos
    private String color;
    
    public FiguraGeometrica() {
        color = "";
    }

    public FiguraGeometrica(String color) {
        this.color = color;
    }
    
    // Getters y Setters
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    // Otros métodos
    
    public abstract double calcularArea();
    
    public abstract double calcularPerimetro();
    
    @Override
    public String toString() {
        return "Color: " + color;
    }
}
