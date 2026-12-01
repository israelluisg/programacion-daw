package ejercicio30;

/**
 *
 * Clase que representa una fecha con su día, mes y año.
 *
 * @author israel
 */
public class Fecha {

    // Atributos
    private int dia;
    private int mes;
    private int anio;

    /**
     * Constructor sin parámetros.
     */
    public Fecha() {
        dia = 0;
        mes = 0;
        anio = 0;
    }

    /**
     * Constructor con parámetros.
     *
     * @param dia día de la fecha.
     * @param mes mes de la fecha.
     * @param anio año de la fecha.
     */
    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // Getters y Setters
    /**
     * Método que devuelve el día de la fecha.
     *
     * @return día de la fecha.
     */
    public int getDia() {
        return dia;
    }

    /**
     * Método que devuelve el mes de la fecha.
     *
     * @return mes de la fecha.
     */
    public int getMes() {
        return mes;
    }

    /**
     * Método que devuelve el año de la fecha.
     *
     * @return año de la fecha.
     */
    public int getAnio() {
        return anio;
    }

    /**
     * Método que establece el día de la fecha.
     *
     * @param dia nuevo día de la fecha.
     */
    public void setDia(int dia) {
        this.dia = dia;
    }

    /**
     * Método que establece el mes de la fecha.
     *
     * @param mes nuevo mes de la fecha.
     */
    public void setMes(int mes) {
        this.mes = mes;
    }

    /**
     * Método que establece el año de la fecha.
     *
     * @param anio nuevo año de la fecha.
     */
    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Otros métodos
    /**
     * Método que devuelve la fecha con el formato dd/mm/aaaa.
     *
     * @return fecha formateada.
     */
    public String mostrarConFormato() {
        String diaFormateado = dia + "";
        String mesFormateado = mes + "";

        // Añado un cero delante de los números de una cifra
        if (dia < 10) {
            diaFormateado = "0" + dia;
        }
        if (mes < 10) {
            mesFormateado = "0" + mes;
        }

        return diaFormateado + "/" + mesFormateado + "/" + anio;
    }

    /**
     * Método que devuelve los datos de la fecha.
     *
     * @return cadena con los datos de la fecha.
     */
    @Override
    public String toString() {
        return "\nDía: " + dia
                + "\nMes: " + mes
                + "\nAño: " + anio;
    }
}
