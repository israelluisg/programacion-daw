package ejercicio25;

/**
 *
 * @author israel
 */
public class Ordenador {

    // Atributos
    private int memoriaRam;
    private int capacidadDiscoDuro;
    private String modeloProcesador;
    private String modeloGrafica;
    private double precio;

    public Ordenador() {
        memoriaRam = 0;
        capacidadDiscoDuro = 0;
        modeloProcesador = "";
        modeloGrafica = "";
        precio = 0.0f;
    }

    public Ordenador(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica, double precio) {
        this.memoriaRam = memoriaRam;
        this.capacidadDiscoDuro = capacidadDiscoDuro;
        this.modeloProcesador = modeloProcesador;
        this.modeloGrafica = modeloGrafica;
        this.precio = precio;
    }
    
    // Getters y Setters
    
    public int getMemoriaRam() {
        return memoriaRam;
    }
    
    public int getCapacidadDiscoDuro() {
        return capacidadDiscoDuro;
    }
    
    public String getModeloProcesador() {
        return modeloProcesador;
    }
    
    public String getModeloGrafica() {
        return modeloGrafica;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }
    
    public void setCapacidadDiscoDuro(int capacidadDiscoDuro) {
        this.capacidadDiscoDuro = capacidadDiscoDuro;
    }
    
    public void setModeloProcesador(String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }
    
    public void setModeloGrafica(String modeloGrafica) {
        this.modeloGrafica = modeloGrafica;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return "Memoria RAM: " + memoriaRam
                + "\nCapacidad del disco duro: " + capacidadDiscoDuro + " GB"
                + "\nModelo del procesador: " + modeloProcesador
                + "\nModelo de la gráfica: " + modeloGrafica
                + "\nPrecio: " + precio + " €";
    }
}
