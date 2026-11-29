package ejercicio25;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * Programa que pide los datos de tres servidores y tres portátiles, crea los
 * objetos y muestra sus datos por pantalla.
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

    /**
     * Método que pide un número entero mayor que 0.
     *
     * @return número entero introducido por el usuario.
     */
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

    /**
     * Método que pide un número decimal mayor que 0.
     *
     * @return número decimal introducido por el usuario.
     */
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

    /**
     * Método que pide una cadena de texto.
     *
     * @return cadena introducida por el usuario.
     */
    public static String pedirString() {
        Scanner entrada = new Scanner(System.in);

        return entrada.nextLine();
    }

    /**
     * Método que pide la cantidad de memoria RAM.
     *
     * @return cantidad de memoria RAM en GB.
     */
    public static int pedirMemoriaRam() {
        System.out.print("Introduzca la memoria RAM de su ordenador (GB): ");

        return pedirEntero();
    }

    /**
     * Método que comprueba si la capacidad del disco duro es múltiplo de 5.
     *
     * @param capacidad capacidad del disco duro.
     * @return true si es múltiplo de 5 y false en caso contrario.
     */
    public static boolean verificarDiscoDuro(int capacidad) {
        return (capacidad % 5) == 0;
    }

    /**
     * Método que pide una capacidad de disco duro múltiplo de 5.
     *
     * @return capacidad del disco duro en GB.
     */
    public static int pedirDiscoDuro() {
        int capacidad;
        boolean validar;

        System.out.print("Introduzca la capacidad del disco duro (GB): ");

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

    /**
     * Método que permite elegir un procesador de la lista.
     *
     * @return modelo del procesador elegido.
     */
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
                case 1 ->
                    modeloElegido = MODELO1;
                case 2 ->
                    modeloElegido = MODELO2;
                case 3 ->
                    modeloElegido = MODELO3;
                case 4 ->
                    modeloElegido = MODELO4;
                case 5 ->
                    modeloElegido = MODELO5;
                case 6 ->
                    modeloElegido = MODELO6;
                default ->
                    System.out.print("Error, elija una opción válida: ");
            }
        } while (numOpcion < 1 || numOpcion > 6);

        return modeloElegido;
    }

    /**
     * Método que pide el modelo de la tarjeta gráfica.
     *
     * @return modelo de la tarjeta gráfica.
     */
    public static String pedirModeloGrafica() {
        System.out.print("Escriba el modelo de su tarjeta gráfica: ");

        return pedirString();
    }

    /**
     * Método que pide el precio del ordenador.
     *
     * @return precio del ordenador en euros.
     */
    public static double pedirPrecio() {
        System.out.print("Introduzca el precio de su ordenador (€): ");

        return pedirDouble();
    }

    /**
     * Método que pide un tamaño de monitor mayor que 14 pulgadas.
     *
     * @return tamaño del monitor en pulgadas.
     */
    public static double pedirTamanioMonitor() {
        double tamanioMonitor;

        System.out.print("Introduzca el tamaño de su monitor (pulgadas): ");

        do {
            tamanioMonitor = pedirDouble();

            if (tamanioMonitor <= 14) {
                System.out.print("Error, introduzca un número mayor que 14: ");
            }
        } while (tamanioMonitor <= 14);

        return tamanioMonitor;
    }

    /**
     * Método que pide el modelo del teclado.
     *
     * @return modelo del teclado.
     */
    public static String pedirModeloTeclado() {
        System.out.print("Introduzca el modelo de su teclado: ");

        return pedirString();
    }

    /**
     * Método que pide el modelo del ratón.
     *
     * @return modelo del ratón.
     */
    public static String pedirModeloRaton() {
        System.out.print("Introduzca el modelo de su ratón: ");

        return pedirString();
    }

    /**
     * Método que pide la marca del portátil.
     *
     * @return marca del portátil.
     */
    public static String pedirMarca() {
        System.out.print("Introduzca la marca de su portátil: ");

        return pedirString();
    }

    /**
     * Método que pide el tamaño de la pantalla del portátil.
     *
     * @return tamaño de la pantalla en pulgadas.
     */
    public static double pedirTamanioPantalla() {
        System.out.print("Introduzca el tamaño de su pantalla (pulgadas): ");

        return pedirDouble();
    }

    /**
     * Método que pide el peso del portátil.
     *
     * @return peso del portátil en kg.
     */
    public static double pedirPeso() {
        System.out.print("Introduzca el peso de su portátil (kg): ");

        return pedirDouble();
    }

    /**
     * Método que muestra los datos de un ordenador.
     *
     * @param titulo título de la información.
     * @param ordenador ordenador cuyos datos se muestran.
     */
    public static void mostrarInformacion(String titulo, Ordenador ordenador) {
        System.out.println("\n---- " + titulo + " ----");
        System.out.println(ordenador);
    }

    /**
     * Método que crea un servidor con los datos del usuario.
     *
     * @param numero número del servidor.
     * @return servidor creado.
     */
    public static Servidor crearServidor(int numero) {
        System.out.println("\n---- Introducción de datos del servidor " + numero + " ----");

        return new Servidor(pedirMemoriaRam(),
                pedirDiscoDuro(), elegirModeloProcesador(),
                pedirModeloGrafica(), pedirPrecio(),
                pedirTamanioMonitor(), pedirModeloTeclado(),
                pedirModeloRaton());
    }

    /**
     * Método que crea un portátil con los datos del usuario.
     *
     * @param numero número del portátil.
     * @return portátil creado.
     */
    public static Portatil crearPortatil(int numero) {
        System.out.println("\n---- Introducción de datos del portátil " + numero + " ----");

        return new Portatil(pedirMemoriaRam(),
                pedirDiscoDuro(), elegirModeloProcesador(),
                pedirModeloGrafica(), pedirPrecio(),
                pedirMarca(), pedirTamanioPantalla(),
                pedirPeso());
    }

    /**
     * Método que establece los datos de un servidor.
     *
     * @param servidor servidor al que se asignan los datos.
     * @param numero número del servidor.
     */
    public static void establecerDatosServidor(Servidor servidor, int numero) {
        System.out.println("\n---- Introducción de datos del servidor " + numero + " ----");

        servidor.setMemoriaRam(pedirMemoriaRam());
        servidor.setCapacidadDiscoDuro(pedirDiscoDuro());
        servidor.setModeloProcesador(elegirModeloProcesador());
        servidor.setModeloGrafica(pedirModeloGrafica());
        servidor.setPrecio(pedirPrecio());
        servidor.setTamanioMonitor(pedirTamanioMonitor());
        servidor.setModeloTeclado(pedirModeloTeclado());
        servidor.setModeloRaton(pedirModeloRaton());
    }

    /**
     * Método que establece los datos de un portátil.
     *
     * @param portatil portátil al que se asignan los datos.
     * @param numero número del portátil.
     */
    public static void establecerDatosPortatil(Portatil portatil, int numero) {
        System.out.println("\n---- Introducción de datos del portátil " + numero + " ----");

        portatil.setMemoriaRam(pedirMemoriaRam());
        portatil.setCapacidadDiscoDuro(pedirDiscoDuro());
        portatil.setModeloProcesador(elegirModeloProcesador());
        portatil.setModeloGrafica(pedirModeloGrafica());
        portatil.setPrecio(pedirPrecio());
        portatil.setMarca(pedirMarca());
        portatil.setTamanioPantalla(pedirTamanioPantalla());
        portatil.setPeso(pedirPeso());
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los cuatro objetos con datos mediante constructores
        Servidor servidor1 = crearServidor(1);
        Servidor servidor2 = crearServidor(2);

        Portatil portatil1 = crearPortatil(1);
        Portatil portatil2 = crearPortatil(2);

        // Creo los objetos con constructor por defecto
        Servidor servidor3 = new Servidor();
        Portatil portatil3 = new Portatil();

        // Establezco los datos del servidor mediante los métodos setters
        establecerDatosServidor(servidor3, 3);

        // Establezco los datos del portátil mediante los métodos setters
        establecerDatosPortatil(portatil3, 3);

        // Muestro la información de todos los objetos creados
        mostrarInformacion("Información del servidor 1", servidor1);
        mostrarInformacion("Información del servidor 2", servidor2);
        mostrarInformacion("Información del servidor 3", servidor3);

        mostrarInformacion("Información del portátil 1", portatil1);
        mostrarInformacion("Información del portátil 2", portatil2);
        mostrarInformacion("Información del portátil 3", portatil3);
    }

}
