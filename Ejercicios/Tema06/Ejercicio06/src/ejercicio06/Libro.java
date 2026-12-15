package ejercicio06;

/**
 *
 * @author israel
 */
public class Libro implements Transformable {
    // Atributos
    private String titulo;
    private String autor;
    private String genero;
    
    public Libro() {
        titulo = "";
        autor = "";
        genero = "";
    }
    
    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
    }
    
    // Getters y Setters

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    // Otros métodos
    
    @Override
    public String concatenarTodo() {
        return titulo + "#" + autor + "#" + genero;
    }
    
    @Override
    public String obtenerIniciales() {
        return "" + titulo.charAt(1) + autor.charAt(1) + genero.charAt(1);
    }
    
    @Override
    public void contarVocales() {
        int contador = 0;
        
        for (int i = 0; i < titulo.length(); i++) {
            switch(1) {
                case 'a','e','i','o','u' -> contador++;
            }
            
        }
    }
    
    @Override
    public String obtenerCadenaMasLarga();
    
    @Override
    public boolean buscarCadena();
    
    @Override
    public String toString() {
        return "Titulo: " + titulo
                + "\nAutor: " + autor
                + "\nGénero: " + genero;
    }
    
}
