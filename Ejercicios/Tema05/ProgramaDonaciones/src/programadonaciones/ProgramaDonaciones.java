package programadonaciones;

import java.util.Scanner;
/**
 *
 * @author israel
 */
public class ProgramaDonaciones {
    
    public static String pedirString() {
        Scanner entrada = new Scanner(System.in);
        
        return entrada.nextLine();
    }
    
    public static String crearEmail() {
        int intentos = 5;
        
        String email;
        boolean validar;
        
        do {
            System.out.print("\nEmail: ");
            email = pedirString();
            
            if (email.contains("@") && (email.endsWith(".es") || email.endsWith(".com"))) {
                validar = true;
            } else {
                intentos--;
                
                if (intentos > 0) {
                    System.out.println("\nEmail incorrecto. Por favor, vuelva a intentarlo.");
                    System.out.println(intentos + " intentos");
                }
                validar = false;
            }
        } while(!validar && intentos > 0);
        
        return email;
    }
    
    public static boolean verificarMayuscula(String contrasenia) {
        String caracter;
        boolean encontrado = false;
        
        for (int i = 0; i < contrasenia.length(); i++) {
            caracter = "" + contrasenia.charAt(i);
            
            if (caracter.equals(caracter.toUpperCase())) {
                encontrado = true;
            }
        }
        
        return encontrado;
    }
    
    public static String crearContrasenia() {
        int intentos = 5;
        
        String contrasenia;
        boolean validar;
        
        do {
            System.out.print("\nContraseña: ");
            contrasenia = pedirString();
            
            if (!verificarMayuscula(contrasenia)) {
                System.out.println("[!] La contraseña no contiene mayúsculas");
                
                validar = false;
            } else {
                intentos--;
                
                if (intentos > 0) {
                    System.out.println("\nEmail incorrecto. Por favor, vuelva a intentarlo.");
                    System.out.println(intentos + " intentos");
                }
                validar = false;
            }
        } while(!validar && intentos > 0);
        
        return contrasenia;
    }
    
    public static void registrarUsuario() {
        System.out.println("- BIENVENIDO/A A LA PLATAFORMA DE DONACIONES -");
        
        System.out.println("Completa el registro para comenzar:");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    }
}