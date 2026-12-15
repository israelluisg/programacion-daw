package ejercicio05;

/**
 *
 * @author israel
 */
public class Test {
    
    public static void mostrarDatosOviparo(Oviparo oviparo) {
        oviparo.obtenerMensajeOviparo();
        oviparo.ponerHuevo();
        oviparo.incubarHuevo();
        oviparo.mostrarNumHuevos();
        
        System.out.println(oviparo);
    }
    
    public static void mostrarDatosVolador(Volador volador) {
        volador.obtenerMensajeVolador();
        volador.aumentarAlturaVuelo();
        volador.bajarAlturaVuelo();
        volador.mostrarAlturaVuelo();
        
        System.out.println(volador);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos
        Ornitorrinco ornitorrinco = new Ornitorrinco("Ornitorrinco1", "Macho", "Negro", 3, 2);
        Murcielago murcielago = new Murcielago("Murcielago1", "Hembra", "Marrón", 2, 20);
        
        // Pruebo los métodos de cada objeto
        System.out.println("--- Ornitorrinco1 ---");
        ornitorrinco.obtenerMensajeOviparo();
        ornitorrinco.ponerHuevo();
        ornitorrinco.incubarHuevo();
        ornitorrinco.mostrarNumHuevos();
        
        System.out.println(ornitorrinco);
        
        System.out.println("\n--- Muercielago1 ---");
        murcielago.obtenerMensajeVolador();
        murcielago.aumentarAlturaVuelo();
        murcielago.bajarAlturaVuelo();
        murcielago.mostrarAlturaVuelo();
        
        System.out.println(murcielago);
        
        // Creo los objetos mediante polimorfismo
        Oviparo ornitorrinco2 = new Ornitorrinco("Ornitorrinco2", "Hembra", "Marrón", 6, 1);
        Volador murcielago2 = new Murcielago("Murcielago2", "Macho", "Negro", 4, 10);
        
        // Pruebo los datos de cada objeto usando polimorfismo
        System.out.println("\n=== Datos mediante polimorfismo ===");
        System.out.println("--- Ornitorrinco2 ---");
        mostrarDatosOviparo(ornitorrinco2);
        
        System.out.println("\n--- Murcielago2 ---");
        mostrarDatosVolador(murcielago2);
    }
}