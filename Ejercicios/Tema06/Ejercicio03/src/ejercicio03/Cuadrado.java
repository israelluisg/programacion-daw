package ejercicio03;

/**
 *
 * Clase que representa un cuadrado con un color y la longitud de su lado.
 *
 * @author israel
 */
public final class Cuadrado extends FiguraGeometrica {

    // Atributos
    private double lado;

    /**
     * Constructor sin parámetros.
     */
    public Cuadrado() {
        super();
        lado = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     * @param lado lado del cuadrado en centímetros.
     */
    public Cuadrado(String color, double lado) {
        super(color);
        this.lado = lado;
    }

    // Getters y Setters
    /**
     * Método que devuelve el lado del cuadrado.
     *
     * @return lado del cuadrado en centímetros.
     */
    public double getLado() {
        return lado;
    }

    /**
     * Método que establece el lado del cuadrado.
     *
     * @param lado nuevo lado del cuadrado en centímetros.
     */
    public void setLado(double lado) {
        this.lado = lado;
    }

    // Otros métodos
    /**
     * Método que calcula el área del cuadrado.
     *
     * @return área en centímetros cuadrados.
     */
    @Override
    public double calcularArea() {
        return Math.pow(lado, 2);
    }

    /**
     * Método que calcula el perímetro del cuadrado.
     *
     * @return perímetro en centímetros.
     */
    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }

    /**
     * Método que devuelve los datos del cuadrado.
     *
     * @return cadena con el color y el lado del cuadrado.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nLado: " + lado + " cm";
    }
}
