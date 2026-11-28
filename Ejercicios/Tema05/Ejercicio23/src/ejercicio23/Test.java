package ejercicio23;

/**
 *
 * Programa que crea dos taxis y dos autobuses mediante sus constructores,
 * asigna sus datos y los muestra por pantalla.
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos con datos mediante constructores
        Taxi taxi1 = new Taxi("4821 MGT", "Toyota Corolla", 140, 125);
        Autobus autobus1 = new Autobus("5638 MBR", "Mercedes-Benz Citaro", 299, 55);

        // Creo los objetos con constructor por defecto
        Taxi taxi2 = new Taxi();
        Autobus autobus2 = new Autobus();

        // Establezco a taxi el valor de los atributos mediante los métodos setters
        taxi2.setMatricula("7392 LKP");
        taxi2.setModelo("Skoda Octavia");
        taxi2.setPotenciaCV(150);
        taxi2.setNumeroLicencia(248);

        // Establezco a autobus el valor de los atributos mediante los métodos setters
        autobus2.setMatricula("9147 LTR");
        autobus2.setModelo("MAN Lion's City");
        autobus2.setPotenciaCV(320);
        autobus2.setNumeroPlazas(65);

        // Muestro la información de todos los objetos creados
        System.out.println("---- Información del taxi 1 ----");
        System.out.println(taxi1);

        System.out.println("\n---- Información del taxi 2 ----");
        System.out.println(taxi2);

        System.out.println("\n---- Información del autobús 1 ----");
        System.out.println(autobus1);

        System.out.println("\n---- Información del autobús 2 ----");
        System.out.println(autobus2);
    }

}
