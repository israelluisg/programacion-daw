package ejercicio03;

/**
 *
 * Clase que representa un círculo con un color y un radio.
 *
 * @author israel
 */
public final class Circulo extends FiguraGeometrica {

    // Atributos
    private double radio;

    /**
     * Constructor sin parámetros.
     */
    public Circulo() {
        super();
        radio = 0.0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     * @param radio radio del círculo en centímetros.
     */
    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }

    // Getters y Setters
    /**
     * Método que devuelve el radio del círculo.
     *
     * @return radio del círculo en centímetros.
     */
    public double getRadio() {
        return radio;
    }

    /**
     * Método que establece el radio del círculo.
     *
     * @param radio nuevo radio del círculo en centímetros.
     */
    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Otros métodos
    /**
     * Método que calcula el área del círculo.
     *
     * @return área en centímetros cuadrados.
     */
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    /**
     * Método que calcula el perímetro del círculo.
     *
     * @return perímetro en centímetros.
     */
    @Override
    public double calcularPerimetro() {
        return Math.PI * 2 * radio;
    }

    /**
     * Método que devuelve los datos del círculo.
     *
     * @return cadena con el color y el radio del círculo.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nRadio: " + radio + " cm";
    }
}
