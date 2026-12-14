package ejercicio03;

/**
 *
 * @author israel
 */
public final class Circulo extends FiguraGeometrica {
    // Atributos
    private double radio;
    
    public Circulo() {
        super();
        radio = 0.0;
    }

    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }
    
    // Getters y Setters

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    // Otros métodos
    
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
    
    @Override
    public double calcularPerimetro() {
        return Math.PI * 2 * radio;
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nRadio: " + radio + "cm";
    }
}
