package ejercicio07;

/**
 *
 * @author israel
 */
public class Televisor implements ControlRemoto {

    // Atributos
    private boolean encendido;
    private int canal;
    private int volumen;

    public Televisor() {
        encendido = false;
        canal = 1;
        volumen = 10;
    }

    public Televisor(boolean encendido, int canal, int volumen) {
        this.encendido = encendido;
        this.canal = canal;
        this.volumen = volumen;
    }

    // Getters y Setters
    public int getCanal() {
        return canal;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    // Otros métodos
    @Override
    public void apagar() {
        if (encendido) {
            System.out.println("La TV se apagará en 10s");
        }
    }

    @Override
    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("Canal: " + canal);
        }
    }

    @Override
    public void bajarVolumen();

    @Override
    public void subirVolumen();

    @Override
    public void cambiarCanal(float canal);

    @Override
    public String toString() {
        return "Encendido: " + encendido
                + "\nCanal: " + canal
                + "\nVolumen: " + volumen;
    }

}
