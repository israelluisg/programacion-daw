package ejercicio04;

/**
 *
 * @author israel
 */
public final class Canido extends Animal {

    // Atributos
    private String sonido;
    private String alimentacion;
    private String habitat;
    private String nombreCientifico;

    public Canido() {
        sonido = "";
        alimentacion = "";
        habitat = "";
        nombreCientifico = "";
    }

    public Canido(String nombre, int edad, double peso, String sonido, String alimentacion, String habitat, String nombreCientifico) {
        super(nombre, edad, peso);
        this.sonido = sonido;
        this.alimentacion = alimentacion;
        this.habitat = habitat;
        this.nombreCientifico = nombreCientifico;
    }

    // Getters y Setters
    public String getSonido() {
        return sonido;
    }

    public String getAlimentacion() {
        return alimentacion;
    }

    public String getHabitat() {
        return habitat;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public void setAlimentacion(String alimentacion) {
        this.alimentacion = alimentacion;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    // Otros métodos
    @Override
    public String obtenerSonido() {
        return "El sonido del " + getNombre() + " es el " + sonido;
    }
    
    @Override
    public String obtenerAlimentacion() {
        return "La alimentación del " + getNombre() + " es " + alimentacion;
    }
    
    @Override
    public String obtenerHabitat() {
        return "El hábitat del " + getNombre() + " es " + habitat;
    }
    
    @Override
    public String obtenerNombreCientifico() {
        return "El nombre científico del " + getNombre() + " es " + nombreCientifico;
    }

    @Override
    public String toString() {
        return "Sonido: " + sonido
                + "\nAlimentacion: " + alimentacion
                + "\nHabitat: " + habitat
                + "\nNombre científico: " + nombreCientifico;
    }

}
