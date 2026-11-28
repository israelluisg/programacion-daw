package ejercicio23;

/**
 *
 * Clase que representa un autobús con los datos de un vehículo y su número de
 * plazas.
 *
 * @author israel
 */
public class Autobus extends Vehiculo {

    // Atributos
    private int numeroPlazas;

    /**
     * Constructor sin parámetros.
     */
    public Autobus() {
        super();
        numeroPlazas = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param matricula matrícula del autobús.
     * @param modelo modelo del autobús.
     * @param potenciaCV potencia en caballos del autobús.
     * @param numeroPlazas número de plazas del autobús.
     */
    public Autobus(String matricula, String modelo, int potenciaCV, int numeroPlazas) {
        super(matricula, modelo, potenciaCV);
        this.numeroPlazas = numeroPlazas;
    }

    // Getters y Setters
    /**
     * Método que devuelve el número de plazas del autobús.
     *
     * @return número de plazas del autobús.
     */
    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    /**
     * Método que establece el número de plazas del autobús.
     *
     * @param numeroPlazas nuevo número de plazas del autobús.
     */
    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }

    /**
     * Método que devuelve los datos del autobús.
     *
     * @return cadena con los datos del autobús.
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nNúmero de plazas: " + numeroPlazas;
    }
}
