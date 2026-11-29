package ejercicio25;

/**
 *
 * @author israel
 */
public class Portatil extends Ordenador {

    // Atributos
    private String marca;
    private double tamañoPantalla;
    private double peso;

    public Portatil() {
        super();
        marca = "";
        tamañoPantalla = 0.0;
        peso = 0.0;
    }

    public Portatil(int memoriaRam, int capacidadDiscoDuro, String modeloProcesador, String modeloGrafica,
            double precio, String marca, double tamañoPantalla, double peso) {

        super(memoriaRam, capacidadDiscoDuro, modeloProcesador, modeloGrafica, precio);
        this.marca = marca;
        this.tamañoPantalla = tamañoPantalla;
        this.peso = peso;
    }

    // Getters y Setters
   
    
    public String getMarca() {
        return marca;
    }
    
    public double getTamañoPantalla() {
        return tamañoPantalla;
    }
    
    public double getPeso() {
        return peso;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setTamañoPantalla(double tamañoPantalla) {
        this.tamañoPantalla = tamañoPantalla;
    }
    
    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    @Override
    public String toString() {
        return super.toString()
                + "\nMarca: " + marca
                + "\nTamaño de la pantalla: " + tamañoPantalla
                + "\nPeso: " + peso;
    }
}
