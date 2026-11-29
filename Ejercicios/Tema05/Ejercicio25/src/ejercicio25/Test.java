package ejercicio25;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author israel
 */
public class Test {

    // CONSTANTES
    static final String MODELO1 = "Intel Core i5-14400";
    static final String MODELO2 = "Intel Core i7-14700K";
    static final String MODELO3 = "Intel Core i9-14900K";
    static final String MODELO4 = "AMD Ryzen 5 7600";
    static final String MODELO5 = "AMD Ryzen 7 7800X3D";
    static final String MODELO6 = "AMD Ryzen 9 7950X";

    public static int pedirEntero() {
        Scanner entrada = new Scanner(System.in);

        int numero = 0;
        boolean validar;

        do {
            try {
                numero = entrada.nextInt();

                if (numero > 0) {
                    validar = true;
                } else {
                    System.out.print("Error, introduzca un número mayor que 0: ");
                    validar = false;
                }

            } catch (InputMismatchException e) {
                System.out.print("Error, introduzca un número entero: ");
                validar = false;
                entrada.nextLine();
            }
        } while (!validar);

        return numero;
    }
    
    public static double pedirDouble() {
        Scanner entrada = new Scanner(System.in);

        double numero = 0.0;
        boolean validar;

        do {
            try {
                numero = entrada.nextDouble();

                if (numero > 0) {
                    validar = true;
                } else {
                    System.out.print("Error, introduzca un número mayor que 0: ");
                    validar = false;
                }

            } catch (InputMismatchException e) {
                System.out.print("Error, introduzca un número válido: ");
                validar = false;
                entrada.nextLine();
            }
        } while (!validar);

        return numero;
    }
    
    public static String pedirString() {
        Scanner entrada = new Scanner(System.in);
        
        return entrada.nextLine();
    }
    
    public static int pedirMemoriaRam() {
        System.out.print("Introduzca la memoria RAM de su ordenador: ");
        
        return pedirEntero();
    }
    
    public static boolean verificarDiscoDuro(int capacidad) {
        return (capacidad % 5) == 0;
    }

    public static int pedirDiscoDuro() {
        int capacidad;
        boolean validar;

        System.out.print("Introduzca la capacidad del disco duro: ");

        do {
            capacidad = pedirEntero();

            if (verificarDiscoDuro(capacidad)) {
                validar = true;
            } else {
                System.out.print("Error, debe introducir un número múltiplo de 5: ");
                validar = false;
            }
        } while (!validar);

        return capacidad;
    }

    public static String elegirModeloProcesador() {
        int numOpcion;
        String modeloElegido = "";
        
        System.out.println("1.- Intel Core i5-14400");
        System.out.println("2.- Intel Core i7-14700K");
        System.out.println("3.- Intel Core i9-14900K");
        System.out.println("4.- AMD Ryzen 5 7600");
        System.out.println("5.- AMD Ryzen 7 7800X3D");
        System.out.println("6.- AMD Ryzen 9 7950X");
        System.out.print("Elija uno de los procesadores de la lista: ");
        
        
        do {
            numOpcion = pedirEntero();
            switch (numOpcion) {
                case 1 -> modeloElegido = MODELO1;
                case 2 -> modeloElegido = MODELO2;
                case 3 -> modeloElegido = MODELO3;
                case 4 -> modeloElegido = MODELO4;
                case 5 -> modeloElegido = MODELO5;
                case 6 -> modeloElegido = MODELO6;
                default -> System.out.print("Error, elija una opción válida: ");
            }
        } while(numOpcion < 1 || numOpcion > 6);
        
        return modeloElegido;
    }
    
    public static String pedirModeloGrafica() {
        System.out.print("Escriba el modelo de su tarjeta gráfica: ");
        
        return pedirString();
    }
    
    public static double pedirPrecio() {
        System.out.print("Intrduzca el precio de su ordenador: ");
        
        return pedirDouble();
    }
    
    public static double pedirTamañoMonitor() {
        double tamañoMonitor;
        
        System.out.print("Introduzca el tamaño de su monitor: ");
        
        do {
            tamañoMonitor = pedirDouble();
            
            if (tamañoMonitor <= 14){
                System.out.print("Error, introduzca un número mayor que 14: ");
            }
        } while(tamañoMonitor <= 14);
        
        return tamañoMonitor;
    }
    
    public static String pedirModeloTeclado() {
        System.out.print("Introduzca el modelo de su teclado: ");
        
        return pedirString();
    }
    
    public static String pedirModeloRaton() {
        System.out.print("Introduzca el modelo de su ratón: ");
        
        return pedirString();
    }
    
    public static String pedirMarca() {
        System.out.print("Introduzca la marca de su portatil: ");
        
        return pedirString();
    }
    
    public static double pedirTamañoPantalla() {
        System.out.print("Introduzca el tamaño de su pantalla: ");
        
        return pedirDouble();
    }
    
    public static double pedirPeso() {
        System.out.print("Introduzca el peso de su portatil: ");
        
        return pedirDouble();
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Servidor servidor1 = new Servidor(pedirMemoriaRam(), 
                pedirDiscoDuro(), elegirModeloProcesador(), 
                pedirModeloGrafica(), pedirPrecio(), 
                pedirTamañoMonitor(), pedirModeloTeclado(), 
                pedirModeloRaton());
        Servidor servidor2 = new Servidor(pedirMemoriaRam(), 
                pedirDiscoDuro(), elegirModeloProcesador(), 
                pedirModeloGrafica(), pedirPrecio(), 
                pedirTamañoMonitor(), pedirModeloTeclado(), 
                pedirModeloRaton());
        
        Portatil portatil1 = new Portatil(pedirMemoriaRam(), 
                pedirDiscoDuro(), elegirModeloProcesador(), 
                pedirModeloGrafica(), pedirPrecio(), 
                pedirMarca(), pedirTamañoPantalla(), 
                pedirPeso());
        Portatil portatil2 = new Portatil(pedirMemoriaRam(), 
                pedirDiscoDuro(), elegirModeloProcesador(), 
                pedirModeloGrafica(), pedirPrecio(), 
                pedirMarca(), pedirTamañoPantalla(), 
                pedirPeso());
        
        Servidor servidor3 = new Servidor();
        Portatil portatil3 = new Portatil();
        
        servidor3.setMemoriaRam(pedirMemoriaRam());
        servidor3.setCapacidadDiscoDuro(pedirDiscoDuro());
        servidor3.setModeloProcesador(elegirModeloProcesador());
        servidor3.setModeloGrafica(pedirModeloGrafica());
        servidor3.setPrecio(pedirPrecio());
        servidor3.setTamañoMonitor(pedirTamañoMonitor());
        servidor3.setModeloTeclado(pedirModeloTeclado());
        servidor3.setModeloRaton(pedirModeloRaton());
        
        portatil3.setMemoriaRam(pedirMemoriaRam());
        portatil3.setCapacidadDiscoDuro(pedirDiscoDuro());
        portatil3.setModeloProcesador(elegirModeloProcesador());
        portatil3.setModeloGrafica(pedirModeloGrafica());
        portatil3.setPrecio(pedirPrecio());
        portatil3.setMarca(pedirMarca());
        portatil3.setTamañoPantalla(pedirTamañoPantalla());
        portatil3.setPeso(pedirPeso());
        
        System.out.println("---- Información servidor1 ----");
        System.out.println(servidor1);
        System.out.println("---- Información servidor2 ----");
        System.out.println(servidor2);
        System.out.println("---- Información servidor3 ----");
        System.out.println(servidor3);
        
        System.out.println("---- Información portatil1 ----");
        System.out.println(portatil1);
        System.out.println("---- Información portatil2 ----");
        System.out.println(portatil2);
        System.out.println("---- Información portatil3 ----");
        System.out.println(portatil3);
    }

}
