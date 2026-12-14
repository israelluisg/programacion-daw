package ejercicio03;

/**
 *
 * Clase que representa un rectángulo con un color, una base y una altura.
 *
 * @author israel
 */
public final class Rectangulo extends FiguraGeometrica {

    // Atributos
    private double base;
    private double altura;

    /**
     * Constructor sin parámetros.
     */
    public Rectangulo() {
        super();
        base = 0.0;
        altura = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     * @param base base del rectángulo en centímetros.
     * @param altura altura del rectángulo en centímetros.
     */
    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    // Getters y Setters
    /**
     * Método que devuelve la base del rectángulo.
     *
     * @return base del rectángulo en centímetros.
     */
    public double getBase() {
        return base;
    }

    /**
     * Método que devuelve la altura del rectángulo.
     *
     * @return altura del rectángulo en centímetros.
     */
    public double getAltura() {
        return altura;
    }

    /**
     * Método que establece la base del rectángulo.
     *
     * @param base nueva base del rectángulo en centímetros.
     */
    public void setBase(double base) {
        this.base = base;
    }

    /**
     * Método que establece la altura del rectángulo.
     *
     * @param altura nueva altura del rectángulo en centímetros.
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Otros métodos
    /**
     * Método que calcula el área del rectángulo.
     *
     * @return área en centímetros cuadrados.
     */
    @Override
    public double calcularArea() {
        return base * altura;
    }

    /**
     * Método que calcula el perímetro del rectángulo.
     *
     * @return perímetro en centímetros.
     */
    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    /**
     * Método que devuelve los datos del rectángulo.
     *
     * @return cadena con el color, la base y la altura del rectángulo.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nBase: " + base + " cm"
                + "\nAltura: " + altura + " cm";
    }
}
