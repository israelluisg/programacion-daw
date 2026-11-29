package ejercicio25;

/**
 *
 * @author israel
 */
public class Servidor extends Ordenador {

    // Atributos
    private double tamañoMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    public Servidor() {
        super();
        tamañoMonitor = 0.0;
        modeloTeclado = "";
        modeloRaton = "";
    }

    public Servidor(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica,
            double precio, double tamañoMonitor, String modeloTeclado, String modeloRaton) {

        super(memoriaRam, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.tamañoMonitor = tamañoMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }

    // Getters y Setters
    
    public double getTamañoMonitor() {
        return tamañoMonitor;
    }
    
    public String getModeloTeclado() {
        return modeloTeclado;
    }
    
    public String getModeloRaton() {
        return modeloRaton;
    }
    
    public void setTamañoMonitor(double tamañoMonitor) {
        this.tamañoMonitor = tamañoMonitor;
    }
    
    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }
    
    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }
    
    @Override
    public String toString() {
        return super.toString()
                + "\nTamaño del monitor: " + tamañoMonitor
                + "\nTeclado: " + modeloTeclado
                + "\nRaton: " + modeloRaton;
    }
}
