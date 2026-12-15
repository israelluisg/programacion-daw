package ejercicio05;

/**
 *
 * @author israel
 */
public class Murcielago extends Mamifero implements Volador {

    // Atributos
    private int alturaVuelo;

    public Murcielago() {
        super();
        alturaVuelo = 0;
    }

    public Murcielago(String nombre, String sexo, String color, int edad, int alturaVuelo) {
        super(nombre, sexo, color, edad);
        this.alturaVuelo = alturaVuelo;
    }

    // Getters y Setters
    public int getNumeroHuevos() {
        return alturaVuelo;
    }

    public void setNumeroHuevos(int alturaVuelo) {
        this.alturaVuelo = alturaVuelo;
    }
    
    // Otros métodos
    
    @Override
    public String obtenerMensajeVolador() {
        return "El murciélago es un animal volador";
    }
    
    @Override
    public void aumentarAlturaVuelo() {
        alturaVuelo += 5;
    }
    
    @Override
    public void bajarAlturaVuelo() {
        alturaVuelo -= 5;
    }
    
    @Override
    public void mostrarAlturaVuelo() {
        System.out.println(getNombre() + " vuela a " + alturaVuelo + " metros");
    }
    
    @Override
    public String toString() {
        return super.toString()
                + "\nAltura de vuelo: " + alturaVuelo + " m";
    }
}
