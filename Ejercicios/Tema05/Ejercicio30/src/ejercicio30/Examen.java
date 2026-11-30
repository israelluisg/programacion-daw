package ejercicio30;

/**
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

    public Examen() {
        nombre = "";
        aula = 0;
        fecha = new Fecha();
        hora = new Hora();
        
        incrementarNumeroExamen();
    }

    public Examen(String nombre, int aula, Fecha fecha, Hora hora) {
        this.nombre = nombre;
        this.aula = aula;
        this.fecha = fecha;
        this.hora = hora;
        
        incrementarNumeroExamen();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getAula() {
        return aula;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public Hora getHora() {
        return hora;
    }
    
     public static int getNumeroExamen() {
        return numeroExamen;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAula(int aula) {
        this.aula = aula;
    }

    public void setFecha(Fecha fecha) {
        this.fecha = fecha;
    }

    public void setHora(Hora hora) {
        this.hora = hora;
    }
    
    // Otros métodos
    
    public static void incrementarNumeroExamen() {
        numeroExamen++;
    }
    
    @Override
    public String toString() {
        return "Asignatura: " + nombre
                + "\nAula: " + aula
                + "\nFecha del examen: " + fecha.mostrarConFormato()
                + "\nHora del examen: " + hora.mostrarConFormato();
    }
}
