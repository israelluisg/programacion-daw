package ejercicio05;

/**
 *
 * @author israel
 */
public class Ornitorrinco extends Mamifero implements Oviparo {
    // Atributos
    private int numeroHuevos;
    
    public Ornitorrinco() {
        super();
        numeroHuevos = 0;
    }
    
    public Ornitorrinco(String nombre, String sexo, String color, int edad, int numeroHuevos) {
        super(nombre, sexo, color, edad);
        this.numeroHuevos = numeroHuevos;
    }
    
    // Getters y Setters

    public int getNumeroHuevos() {
        return numeroHuevos;
    }

    public void setNumeroHuevos(int numeroHuevos) {
        this.numeroHuevos = numeroHuevos;
    }
    
    // Otros métodos
    
    @Override
    public String obtenerMensajeOviparo() {
        return "El ornitorrinco es un mamífero ovíparo";
    }
    
    @Override
    public void ponerHuevo() {
        numeroHuevos++;
    }
    
    @Override
    public void incubarHuevo() {
        numeroHuevos--;
    }
    
    @Override
    public void mostrarNumHuevos() {
        System.out.println(getNombre() + " tiene " + numeroHuevos + " huevos");
    }
    
    @Override
    public String toString() {
        return super.toString()
                + "\nNúmero de huevos: " + numeroHuevos;
    }
    
}
