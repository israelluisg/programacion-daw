package ejercicio30;

/**
 *
 * @author israel
 */
public class Fecha {

    // Atributos
    private int dia;
    private int mes;
    private int año;

    public Fecha() {
        dia = 0;
        mes = 0;
        año = 0;
    }

    public Fecha(int dia, int mes, int año) {
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    // Getters y Setters
    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAño() {
        return año;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public void setAño(int año) {
        this.año = año;
    }

    // Otros métodos
    public String mostrarConFormato() {
        String diaFormateado = dia + "";
        String mesFormateado = mes + "";
        String añoFormateado = año + "";

        if (dia < 10) {
            diaFormateado = "0" + dia;
        }
        if (mes < 10) {
            mesFormateado = "0" + mes;
        }

        return diaFormateado + "/" + mesFormateado + "/" + añoFormateado;
    }

    @Override
    public String toString() {
        return "\nDía: " + dia
                + "\nMes: " + mes
                + "\nAño: " + año;
    }
}
