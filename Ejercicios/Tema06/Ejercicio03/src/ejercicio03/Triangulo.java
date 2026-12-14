package ejercicio03;

/**
 *
 * Clase abstracta que representa un triángulo con un color, una base y una
 * altura.
 *
 * @author israel
 */
public abstract class Triangulo extends FiguraGeometrica {

    // Atributos
    private double base;
    private double altura;

    /**
     * Constructor sin parámetros.
     */
    public Triangulo() {
        super();
        base = 0.0;
        altura = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     * @param base base del triángulo en centímetros.
     * @param altura altura del triángulo en centímetros.
     */
    public Triangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    // Getters y Setters
    /**
     * Método que devuelve la base del triángulo.
     *
     * @return base del triángulo en centímetros.
     */
    public double getBase() {
        return base;
    }

    /**
     * Método que devuelve la altura del triángulo.
     *
     * @return altura del triángulo en centímetros.
     */
    public double getAltura() {
        return altura;
    }

    /**
     * Método que establece la base del triángulo.
     *
     * @param base nueva base del triángulo en centímetros.
     */
    public void setBase(double base) {
        this.base = base;
    }

    /**
     * Método que establece la altura del triángulo.
     *
     * @param altura nueva altura del triángulo en centímetros.
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Otros métodos
    /**
     * Método que calcula el área del triángulo.
     *
     * @return área en centímetros cuadrados.
     */
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    /**
     * Método que devuelve los datos del triángulo.
     *
     * @return cadena con el color, la base y la altura del triángulo.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nBase: " + base + " cm"
                + "\nAltura: " + altura + " cm";
    }
}
