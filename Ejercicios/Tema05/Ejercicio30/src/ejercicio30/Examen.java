package ejercicio30;

/**
 *
 * Clase que representa un examen con su asignatura, aula, fecha y hora.
 *
 * @author israel
 */
public class Examen {

    // Atributos
    private String nombre;
    private int aula;
    private Fecha fecha;
    private Hora hora;
    
    // Atributos estáticos
    private static int numeroExamen = 1;

    /**
     * Constructor sin parámetros.
     */
    public Examen() {
        nombre = "";
        aula = 0;
        fecha = new Fecha();
        hora = new Hora();
        
        incrementarNumeroExamen();
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre de la asignatura.
     * @param aula aula del examen.
     * @param fecha fecha del examen.
     * @param hora hora del examen.
     */
    public Examen(String nombre, int aula, Fecha fecha, Hora hora) {
        this.nombre = nombre;
        this.aula = aula;
        this.fecha = fecha;
        this.hora = hora;
        
        incrementarNumeroExamen();
    }

    // Getters y Setters
    /**
     * Método que devuelve el nombre de la asignatura.
     *
     * @return nombre de la asignatura.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método que devuelve el aula del examen.
     *
     * @return aula del examen.
     */
    public int getAula() {
        return aula;
    }

    /**
     * Método que devuelve la fecha del examen.
     *
     * @return fecha del examen.
     */
    public Fecha getFecha() {
        return fecha;
    }

    /**
     * Método que devuelve la hora del examen.
     *
     * @return hora del examen.
     */
    public Hora getHora() {
        return hora;
    }
    
    /**
     * Método que devuelve el número del siguiente examen.
     *
     * @return número del siguiente examen.
     */
     public static int getNumeroExamen() {
        return numeroExamen;
    }


    /**
     * Método que establece el nombre de la asignatura.
     *
     * @param nombre nuevo nombre de la asignatura.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Método que establece el aula del examen.
     *
     * @param aula nueva aula del examen.
     */
    public void setAula(int aula) {
        this.aula = aula;
    }

    /**
     * Método que establece la fecha del examen.
     *
     * @param fecha nueva fecha del examen.
     */
    public void setFecha(Fecha fecha) {
        this.fecha = fecha;
    }

    /**
     * Método que establece la hora del examen.
     *
     * @param hora nueva hora del examen.
     */
    public void setHora(Hora hora) {
        this.hora = hora;
    }
    
    // Otros métodos
    
    /**
     * Método que incrementa el número de examen.
     */
    public static void incrementarNumeroExamen() {
        numeroExamen++;
    }
    
    /**
     * Método que devuelve los datos del examen.
     *
     * @return cadena con los datos del examen.
     */
    @Override
    public String toString() {
        return "Asignatura: " + nombre
                + "\nAula: " + aula
                + "\nFecha del examen: " + fecha.mostrarConFormato()
                + "\nHora del examen: " + hora.mostrarConFormato();
    }
}
