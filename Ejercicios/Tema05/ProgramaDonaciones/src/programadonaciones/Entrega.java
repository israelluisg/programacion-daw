package programadonaciones;

/**
 *
 * @author israel
 */
public class Entrega {
    // Atributos
    private double dinero;
    private String nombreProducto;
    private int hora;
    private String puntoEntrega;
    private String email;
    
    // Constantes
    final static String PUNTO_ENTREGA1 = "Avda. Plasencia, 20. CP:10600. Horario: 9 - 14";
    final static String PUNTO_ENTREGA2 = "Avda. Salamanca, 3. CP:10600. Horario: 10 - 14";
    
    public Entrega() {
        dinero = 0.0;
        nombreProducto = "";
        hora = 0;
        puntoEntrega = "";
        email = "";
    }
    
    public Entrega(double dinero, String nombreProducto, int hora, String puntoEntrega, String email) {
        this.dinero = dinero;
        this.nombreProducto = nombreProducto;
        this.hora = hora;
        this.puntoEntrega = puntoEntrega;
        this.email = email;
    }
    
    // Getters y Setters
    
    public double getDinero() {
        return dinero;
    }
    
    public String getNombreProducto() {
        return nombreProducto;
    }
    
    public int getHora() {
        return hora;
    }
    
    public String getPuntoEntrega() {
        return puntoEntrega;
    }
    
    public String getEmial() {
        return email;
    }
    
    public void setDinero(double dinero) {
        this.dinero = dinero;
    }
    
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }
    
    public void setHora(int hora) {
        this.hora = hora;
    }
    
    public void setPuntoEntrega(String puntoEntrega) {
        this.puntoEntrega = puntoEntrega;
    }
    
    public void setEmail(String email) {
        this.email = email;
    } 
    
    @Override
    public String toString() {
        return "Dinero: " + dinero
                + "\nProducto: " + nombreProducto
                + "\nHora: " + hora
                + "\nPunto de entrega: " + puntoEntrega
                + "\nEmail: " + email;
    }
}