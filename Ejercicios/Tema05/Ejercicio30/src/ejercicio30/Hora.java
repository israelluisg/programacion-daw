package ejercicio30;

/**
 *
 * Clase que representa una hora con sus horas y minutos.
 *
 * @author israel
 */
public class Hora {

    // Atributos
    private int hora;
    private int minuto;

    /**
     * Constructor sin parámetros.
     */
    public Hora() {
        hora = 0;
        minuto = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param hora hora.
     * @param minuto minuto.
     */
    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    // Getters y Setters
    /**
     * Método que devuelve la hora.
     *
     * @return hora.
     */
    public int getHora() {
        return hora;
    }

    /**
     * Método que devuelve el minuto.
     *
     * @return minuto.
     */
    public int getMinuto() {
        return minuto;
    }

    /**
     * Método que establece la hora.
     *
     * @param hora nueva hora.
     */
    public void setHora(int hora) {
        this.hora = hora;
    }

    /**
     * Método que establece el minuto.
     *
     * @param minuto nuevo minuto.
     */
    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    // Otros métodos
    /**
     * Método que devuelve la hora con el formato hh:mm.
     *
     * @return hora formateada.
     */
    public String mostrarConFormato() {
        String horaFormateada = hora + "";
        String minutoFormateado = minuto + "";

        // Añado un cero delante de los números de una cifra
        if (hora < 10) {
            horaFormateada = "0" + hora;
        }
        if (minuto < 10) {
            minutoFormateado = "0" + minuto;
        }

        return horaFormateada + ":" + minutoFormateado;
    }

    /**
     * Método que devuelve los datos de la hora.
     *
     * @return cadena con los datos de la hora.
     */
    @Override
    public String toString() {
        return "\nHora: " + hora
                + "\nMinuto: " + minuto;
    }
}
