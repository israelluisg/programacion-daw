package programadonaciones;

/**
 *
 * @author israel
 */
public class Usuario {
    // Atributos
    private String email;
    private String contrasenia;
    
    public Usuario() {
        email = "";
        contrasenia = "";
    }
    
    public Usuario(String email, String contrasenia) {
        this.email = email;
        this.contrasenia = contrasenia;
    }
    
    // Getters y Setters
    
    public String getEmail() {
        return email;
    }
    
    public String getContrasenia() {
        return contrasenia;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    
    @Override
    public String toString() {
        return "Email: " + email
                + "\nContraseña: " + contrasenia;
    }
}