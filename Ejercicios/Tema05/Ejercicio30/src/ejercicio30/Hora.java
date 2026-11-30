package ejercicio30;

/**
 *
 * @author israel
 */
public class Hora {

    // Atributos
    private int hora;
    private int minuto;

    public Hora() {
        hora = 0;
        minuto = 0;
    }

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    // Getters y Setters
    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    // Otros métodos
    public String mostrarConFormato() {
        String horaFormateado = hora + "";
        String minutoFormateado = minuto + "";

        if (hora < 10) {
            horaFormateado = "0" + hora;
        }
        if (minuto < 10) {
            minutoFormateado = "0" + minuto;
        }

        return horaFormateado + ":" + minutoFormateado;
    }

    @Override
    public String toString() {
        return "\nHora: " + hora
                + "\nMinuto: " + minuto;
    }
}
