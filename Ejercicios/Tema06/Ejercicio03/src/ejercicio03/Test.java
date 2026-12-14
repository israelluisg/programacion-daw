package ejercicio03;

/**
 *
 * @author israel
 */
public class Test {
    
    public static void mostrarCalculo(FiguraGeometrica figura) {
        System.out.println("Área: " + figura.calcularArea());
        System.out.println("Perímetro: " + figura.calcularPerimetro());
        
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear objetos de cada subclase
        Circulo circulo = new Circulo("Verde", 3.5);
        Rectangulo rectangulo = new Rectangulo("Morado", 10.6, 5.3);
        Cuadrado cuadrado = new Cuadrado("Rojo", 5.2);
        TrianguloRectangulo trianguloRectangulo = new TrianguloRectangulo("Azul", 5.2, 5);
        
        // Cálculos de cada subclase
        System.out.println("--- Cálculos círculo ---");
        System.out.println("Área: " + circulo.calcularArea());
        System.out.println("Perímetro: " + circulo.calcularPerimetro());
        
        System.out.println("\n--- Cálculos rectángulo ---");
        System.out.println("Área: " + rectangulo.calcularArea());
        System.out.println("Perímetro: " + rectangulo.calcularPerimetro());
        
        System.out.println("\n--- Cálculos cuadrado ---");
        System.out.println("Área: " + cuadrado.calcularArea());
        System.out.println("Perímetro: " + cuadrado.calcularPerimetro());
        
        System.out.println("\n--- Cálculos triángulo rectángulo ---");
        System.out.println("El triángulo es: " + trianguloRectangulo.comprobarTrianguloRectangulo());
        System.out.println("Hipotenusa: " + trianguloRectangulo.calcularHipotenusa());
        System.out.println("Área: " + trianguloRectangulo.calcularArea());
        System.out.println("Perímetro: " + trianguloRectangulo.calcularPerimetro());
        
        // Creo los objetos usando polimorfismo
        FiguraGeometrica circulo2 = new Circulo("Cian", 2);
        FiguraGeometrica rectangulo2 = new Rectangulo("Celeste", 6.6, 3.3);
        FiguraGeometrica cuadrado2 = new Cuadrado("Violeta", 7);
        FiguraGeometrica trianguloRectangulo2 = new TrianguloRectangulo("Negro", 3, 3);
        
        // Cálculo de cada objeto creado por polimorfismo
        System.out.println("--- Cálculos círculo 2 ---");
        mostrarCalculo(circulo2);
        System.out.println("\n--- Cálculos recángulo 2 ---");
        mostrarCalculo(rectangulo2);
        System.out.println("\n--- Cálculos cuadrado 2 ---");
        mostrarCalculo(cuadrado2);
        System.out.println("\n--- Cálculos triángulo rectángulo 2 ---");
        System.out.println("El triángulo es: " + trianguloRectangulo.comprobarTrianguloRectangulo());
        System.out.println("Hipotenusa: " + trianguloRectangulo2.calcularHipotenusa());
        mostrarCalculo(trianguloRectangulo2);
    }
}