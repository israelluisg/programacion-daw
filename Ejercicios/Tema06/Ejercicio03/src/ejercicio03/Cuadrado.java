package ejercicio03;

/**
 *
 * @author israel
 */
public final class Cuadrado extends FiguraGeometrica {
    // Atributos
    private double lados;
    
    public Cuadrado() {
        super();
        lados = 0.0;
    }

    public Cuadrado(String color, double lados) {
        super(color);
        this.lados = lados;
    }
    
    // Getters y Setters

    public double getLados() {
        return lados;
    }

    public void setLados(double lados) {
        this.lados = lados;
    }
    
    // Otros métodos
    
    @Override
    public double calcularArea() {
        return Math.pow(lados, 2);
    }
    
    @Override
    public double calcularPerimetro() {
        return 4 * lados;
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nLados: " + lados + "cm";
    }
}
