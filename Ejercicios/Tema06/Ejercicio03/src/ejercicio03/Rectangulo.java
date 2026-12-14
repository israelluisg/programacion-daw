package ejercicio03;

/**
 *
 * @author israel
 */
public final class Rectangulo extends FiguraGeometrica {
    // Atributos
    private double base;
    private double altura;
    
    public Rectangulo() {
        super();
        base = 0.0;
        altura = 0.0;
    }

    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }
    
    // Getters y Setters

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }    
    
    public void setBase(double base) {
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    // Otros métodos
    
    @Override
    public double calcularArea() {
        return base * altura;
    }
    
    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nBase: " + base + "cm"
                + "\nAltura: " + altura + "cm";
    }
}
