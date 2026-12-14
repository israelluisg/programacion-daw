package ejercicio03;

/**
 *
 * Clase que representa un triángulo rectángulo y permite calcular su
 * hipotenusa, su perímetro y determinar su tipo.
 *
 * @author israel
 */
public final class TrianguloRectangulo extends Triangulo {

    /**
     * Constructor sin parámetros.
     */
    public TrianguloRectangulo() {
        super();
    }

    /**
     * Constructor con parámetros.
     *
     * @param color color de la figura.
     * @param base base del triángulo en centímetros.
     * @param altura altura del triángulo en centímetros.
     */
    public TrianguloRectangulo(String color, double base, double altura) {
        super(color, base, altura);
    }

    // Otros métodos
    /**
     * Método que calcula la hipotenusa del triángulo rectángulo.
     *
     * @return hipotenusa en centímetros.
     */
    public double calcularHipotenusa() {
        return Math.sqrt(Math.pow(getBase(), 2) + Math.pow(getAltura(), 2));
    }

    /**
     * Método que determina el tipo de triángulo según la longitud de sus lados.
     * Un triángulo rectángulo válido no puede ser equilátero.
     *
     * @return cadena con el tipo de triángulo.
     */
    public String comprobarTrianguloRectangulo() {
        double hipotenusa = calcularHipotenusa();

        if (getBase() == getAltura()) {
            if (getBase() == hipotenusa) {
                return "Equilátero";
            } else {
                return "Isósceles";
            }
        } else {
            return "Escaleno";
        }
    }

    /**
     * Método que calcula el perímetro del triángulo rectángulo.
     *
     * @return perímetro en centímetros.
     */
    @Override
    public double calcularPerimetro() {
        return getBase() + getAltura() + calcularHipotenusa();
    }

    /**
     * Método que devuelve los datos del triángulo rectángulo.
     *
     * @return cadena con el color, la base y la altura del triángulo.
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
