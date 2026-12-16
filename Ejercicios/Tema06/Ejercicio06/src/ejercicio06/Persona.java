package ejercicio06;

/**
 *
 * @author israel
 */
public class Persona implements Transformable {
    // Atributos
    private String nombre;
    private String apellidos;
    private String alias;
    
    public Persona() {
        nombre = "";
        apellidos = "";
        alias = "";
    }
    
    public Persona(String nombre, String apellidos, String alias) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.alias = alias;
    }
    
    // Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getAlias() {
        return alias;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }
    
    // Otros métodos
    
    @Override
    public String concatenarTodo() {
        return nombre + "#" + apellidos + "#" + alias;
    }
    
    @Override
    public String obtenerIniciales() {
        return "" + nombre.charAt(0) + apellidos.charAt(0) + alias.charAt(0);
    }
    
    @Override
    public void contarVocales() {
        int contador = 0;
        
        for (int i = 0; i < nombre.length(); i++) {
            switch(1) {
                case 'a','e','i','o','u' -> contador++;
            }
            
        }
    }
    
    @Override
    public String obtenerCadenaMasLarga() {
        int longitudTitulo = nombre.length();
        int longitudAutor = apellidos.length();
        int longitudGenero = alias.length();
        
        if (longitudTitulo >= longitudAutor && longitudTitulo >= longitudGenero) {
            return nombre;
        } else if (longitudAutor >= longitudTitulo && longitudAutor >= longitudGenero) {
            return apellidos;
        } else {
            return alias;
        }
    }
    
    @Override
    public boolean buscarCadena(String cadena) {
        int longitudTitulo = nombre.length();
        int longitudAutor = apellidos.length();
        int longitudGenero = alias.length();
        int logitudCadena = cadena.length();
        
        return logitudCadena == longitudTitulo || logitudCadena == longitudAutor
                || logitudCadena == longitudGenero;
    }
    
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nApellidos: " + apellidos
                + "\nAlias: " + alias;
    }
    
}
