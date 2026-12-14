package ejercicio03;

/**
 *
 * @author israel
 */
public final class TrianguloRectangulo extends FiguraGeometrica {
    // Atributos
    private double base;
    private double altura;
    
    public TrianguloRectangulo() {
        super();
        base = 0.0;
        altura = 0.0;
    }

    public TrianguloRectangulo(String color, double base, double altura) {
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
    
    public double calcularHipotenusa() {
        return Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));
    }
    
    public String comprobarTrianguloRectangulo() {
        double hipotenusa = calcularHipotenusa();
        
        if (base == altura) {
            if (base == hipotenusa) {
                return "Equilatero";
            } else {
                return "Isóceles"; 
            }
        } else {
            return "Escaleno";
        }
    }
    
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
    
    @Override
    public double calcularPerimetro() {
        return base + altura + calcularHipotenusa();
    }
    
    @Override
    public String toString() {
        return super.toString() 
                + "\nBase: " + base + "cm"
                + "\nAltura: " + altura + "cm";
    }
}
