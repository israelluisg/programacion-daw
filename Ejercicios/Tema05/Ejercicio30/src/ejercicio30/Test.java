package ejercicio30;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * Programa que pide los datos de tres exámenes, crea los objetos y muestra sus
 * datos por pantalla.
 *
 * @author israel
 */
public class Test {

    /**
     * Método que pide un número entero y comprueba que sea válido.
     *
     * @return número entero introducido por el usuario.
     */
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

    /**
     * Método que pide un dato de la fecha u hora dentro del rango indicado.
     *
     * @param frase dato que se solicita.
     * @param minimo valor mínimo permitido.
     * @param maximo valor máximo permitido.
     * @return número introducido dentro del rango.
     */
    public static int pedirFechaYHora(String frase, int minimo, int maximo) {
        int numero;

        System.out.print("Introduzca " + frase + " del examen: ");

        do {
            numero = pedirNumero();

            if (numero < minimo || numero > maximo) {
                System.out.print("Error, introduzca un número entre "
                        + minimo + " y " + maximo + ": ");
            }
        } while (numero < minimo || numero > maximo);

        return numero;
    }

    /**
     * Método que pide el nombre de la asignatura.
     *
     * @return nombre de la asignatura.
     */
    public static String pedirNombre() {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduzca la asignatura del examen: ");

        return entrada.nextLine();
    }

    /**
     * Método que pide el aula del examen.
     *
     * @return aula del examen.
     */
    public static int pedirAula() {
        System.out.print("Introduzca el aula del examen: ");

        return pedirNumero();
    }

    /**
     * Método que pide el día del examen entre 1 y 31.
     *
     * @return día del examen.
     */
    public static int pedirDia() {
        return pedirFechaYHora("el día", 1, 31);
    }

    /**
     * Método que pide el mes del examen entre 1 y 12.
     *
     * @return mes del examen.
     */
    public static int pedirMes() {
        return pedirFechaYHora("el mes", 1, 12);
    }

    /**
     * Método que pide el año del examen entre 1900 y 2016.
     *
     * @return año del examen.
     */
    public static int pedirAnio() {
        return pedirFechaYHora("el año", 1900, 2016);
    }

    /**
     * Método que pide la hora del examen entre 0 y 23.
     *
     * @return hora del examen.
     */
    public static int pedirHora() {
        return pedirFechaYHora("la hora", 0, 23);
    }

    /**
     * Método que pide el minuto del examen entre 0 y 60.
     *
     * @return minuto del examen.
     */
    public static int pedirMinuto() {
        return pedirFechaYHora("el minuto", 0, 60);
    }

    /**
     * Método que crea una fecha con los datos del usuario.
     *
     * @return fecha creada.
     */
    public static Fecha crearFecha() {
        return new Fecha(pedirDia(), pedirMes(), pedirAnio());
    }

    /**
     * Método que crea una hora con los datos del usuario.
     *
     * @return hora creada.
     */
    public static Hora crearHora() {
        return new Hora(pedirHora(), pedirMinuto());
    }

    /**
     * Método que crea un examen con los datos del usuario.
     *
     * @return examen creado.
     */
    public static Examen crearExamen() {
        System.out.println("\n---- Introducción de datos examen " + Examen.getNumeroExamen() + " ----");

        return new Examen(pedirNombre(), pedirAula(), crearFecha(), crearHora());
    }

    /**
     * Método que muestra los datos de un examen.
     *
     * @param examen examen cuyos datos se muestran.
     */
    public static void mostrarInformacionExamen(Examen examen) {
        System.out.println("\n---- Información de examen ----");

        System.out.println(examen);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los tres exámenes con los datos del usuario
        Examen examen1 = crearExamen();
        Examen examen2 = crearExamen();
        Examen examen3 = crearExamen();

        // Muestro la información de los exámenes creados
        mostrarInformacionExamen(examen1);
        mostrarInformacionExamen(examen2);
        mostrarInformacionExamen(examen3);
    }

}
