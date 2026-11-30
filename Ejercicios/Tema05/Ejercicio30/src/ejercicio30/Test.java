package ejercicio30;

import java.util.InputMismatchException;
import java.util.Scanner;
/**
 *
 * @author israel
 */
public class Test {
    
    public static int pedirNumero() {
        Scanner entrada = new Scanner(System.in);
        
        int numero = 0;
        boolean validar;
        
        do {
            try {
                numero = entrada.nextInt();
                validar = true;
            } catch (InputMismatchException e) {
                System.out.print("Error, introduzca un número entero: ");
                validar = false;
                entrada.nextLine();
            }
        } while (!validar);
        
        return numero;
    }
    
    public static int pedirFechaYHora(String frase, int rango1, int rango2) {
        int fecha;
        boolean validarRango;
        
        System.out.print("Introduzca " + frase + " del examen: ");
        
        do {
            fecha = pedirNumero();
                        
            if (fecha < rango1 || fecha > rango2) {
                System.out.print("Error, introduzca un número entre " 
                        + rango1 + " y " + rango2 + ": ");
            }
        } while (fecha < rango1 || fecha > rango2);
        
        return fecha;
    }
    
    public static String pedirNombre() {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Intrduzca la asignatura del examen: ");
        
        return entrada.nextLine();
    }
    
    public static int pedirAula() {
        System.out.print("Introduzca el aula del examen: ");
        
        return pedirNumero();
    }
    
    public static int pedirDia() {
        return pedirFechaYHora("el día", 1, 31);
    }
    
    public static int pedirMes() {
        return pedirFechaYHora("el mes", 1, 12);
    }
    
    public static int pedirAño() {
        return pedirFechaYHora("el año", 1900, 2016);
    }
    
    public static int pedirHora() {
        return pedirFechaYHora("la hora", 0, 23);
    }
    
    public static int pedirMinuto() {
        return pedirFechaYHora("el minuto", 0, 60);
    }
    
    public static Fecha crearFecha() {
        return new Fecha(pedirDia(), pedirMes(), pedirAño());
    }
    
    public static Hora crearHora() {
        return new Hora(pedirHora(), pedirMinuto());
    }
    
    public static Examen crearExamen() {
        System.out.println("\n---- Introducción de datos examen " + Examen.getNumeroExamen() + " ----");
        
        return new Examen(pedirNombre(), pedirAula(), crearFecha(), crearHora());
    }
    
    public static void mostrarInformacionExamen(Examen examen) {        
        System.out.println("\n---- Información de examen ----");
        
        System.out.println(examen);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Examen examen1 = crearExamen();
        Examen examen2 = crearExamen();
        Examen examen3 = crearExamen();
        
        mostrarInformacionExamen(examen1);
        mostrarInformacionExamen(examen2);
        mostrarInformacionExamen(examen3);
    }

}
