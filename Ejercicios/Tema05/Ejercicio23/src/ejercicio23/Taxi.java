package ejercicio23;

/**
 *
 * Clase que representa un taxi con los datos de un vehículo y su número de
 * licencia.
 *
 * @author israel
 */
public class Taxi extends Vehiculo {

    // Atributos
    private int numeroLicencia;

    /**
     * Constructor sin parámetros.
     */
    public Taxi() {
        super();
        numeroLicencia = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param matricula matrícula del taxi.
     * @param modelo modelo del taxi.
     * @param potenciaCV potencia en caballos del taxi.
     * @param numeroLicencia número de licencia del taxi.
     */
    public Taxi(String matricula, String modelo, int potenciaCV, int numeroLicencia) {
        super(matricula, modelo, potenciaCV);
        this.numeroLicencia = numeroLicencia;
    }

    // Getters y Setters
    /**
     * Método que devuelve el número de licencia del taxi.
     *
     * @return número de licencia del taxi.
     */
    public int getNumeroLicencia() {
        return numeroLicencia;
    }

    /**
     * Método que establece el número de licencia del taxi.
     *
     * @param numeroLicencia nuevo número de licencia del taxi.
     */
    public void setNumeroLicencia(int numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    /**
     * Método que devuelve los datos del taxi.
     *
     * @return cadena con los datos del taxi.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nNúmero de licencia: " + numeroLicencia;
    }
}
