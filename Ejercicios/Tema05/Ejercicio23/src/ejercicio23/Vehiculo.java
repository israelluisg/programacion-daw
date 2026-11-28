package ejercicio23;

/**
 *
 * Clase que representa un vehículo con su matrícula, modelo y potencia.
 *
 * @author israel
 */
public class Vehiculo {

    // Atributos
    private String matricula;
    private String modelo;
    private int potenciaCV;

    /**
     * Constructor sin parámetros.
     */
    public Vehiculo() {
        matricula = "";
        modelo = "";
        potenciaCV = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param matricula matrícula del vehículo.
     * @param modelo modelo del vehículo.
     * @param potenciaCV potencia en caballos del vehículo.
     */
    public Vehiculo(String matricula, String modelo, int potenciaCV) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.potenciaCV = potenciaCV;
    }

    // Getters y Setters
    /**
     * Método que devuelve la matrícula del vehículo.
     *
     * @return matrícula del vehículo.
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Método que devuelve el modelo del vehículo.
     *
     * @return modelo del vehículo.
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Método que devuelve la potencia en caballos del vehículo.
     *
     * @return potencia en caballos del vehículo.
     */
    public int getPotenciaCV() {
        return potenciaCV;
    }

    /**
     * Método que establece la matrícula del vehículo.
     *
     * @param matricula nueva matrícula del vehículo.
     */
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    /**
     * Método que establece el modelo del vehículo.
     *
     * @param modelo nuevo modelo del vehículo.
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Método que establece la potencia en caballos del vehículo.
     *
     * @param potenciaCV nueva potencia en caballos del vehículo.
     */
    public void setPotenciaCV(int potenciaCV) {
        this.potenciaCV = potenciaCV;
    }

    /**
     * Método que devuelve los datos del vehículo.
     *
     * @return cadena con los datos del vehículo.
     */
    @Override
    public String toString() {
        return "Matrícula: " + matricula
                + "\nModelo: " + modelo
                + "\nPotencia (CV): " + potenciaCV;
    }
}
