package ejercicio03;

/**
 *
 * Programa que crea objetos de las clases Circulo, Rectangulo, Cuadrado y
 * TrianguloRectangulo, prueba sus métodos y calcula de nuevo sus áreas y
 * perímetros mediante polimorfismo.
 *
 * @author israel
 */
public class Test {

    /**
     * Método que muestra el área y el perímetro de una figura geométrica.
     *
     * @param figura figura geométrica de la que se realizan los cálculos.
     */
    public static void mostrarCalculo(FiguraGeometrica figura) {
        System.out.println("Área: " + figura.calcularArea() + " cm²");
        System.out.println("Perímetro: " + figura.calcularPerimetro() + " cm");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos de cada subclase
        Circulo circulo = new Circulo("Verde", 3.5);
        Rectangulo rectangulo = new Rectangulo("Morado", 10.6, 5.3);
        Cuadrado cuadrado = new Cuadrado("Rojo", 5.2);
        TrianguloRectangulo trianguloRectangulo = new TrianguloRectangulo("Azul", 5.2, 5);

        // Cálculos de cada subclase
        System.out.println("--- Cálculos círculo ---");
        System.out.println("Área: " + circulo.calcularArea() + " cm²");
        System.out.println("Perímetro: " + circulo.calcularPerimetro() + " cm");

        System.out.println("\n--- Cálculos rectángulo ---");
        System.out.println("Área: " + rectangulo.calcularArea() + " cm²");
        System.out.println("Perímetro: " + rectangulo.calcularPerimetro() + " cm");

        System.out.println("\n--- Cálculos cuadrado ---");
        System.out.println("Área: " + cuadrado.calcularArea() + " cm²");
        System.out.println("Perímetro: " + cuadrado.calcularPerimetro() + " cm");

        System.out.println("\n--- Cálculos triángulo rectángulo ---");
        System.out.println("El triángulo es: " + trianguloRectangulo.comprobarTrianguloRectangulo());
        System.out.println("Hipotenusa: " + trianguloRectangulo.calcularHipotenusa() + " cm");
        System.out.println("Área: " + trianguloRectangulo.calcularArea() + " cm²");
        System.out.println("Perímetro: " + trianguloRectangulo.calcularPerimetro() + " cm");

        // Creo los objetos usando polimorfismo
        FiguraGeometrica circulo2 = new Circulo("Cian", 2);
        FiguraGeometrica rectangulo2 = new Rectangulo("Celeste", 6.6, 3.3);
        FiguraGeometrica cuadrado2 = new Cuadrado("Violeta", 7);
        FiguraGeometrica trianguloRectangulo2 = new TrianguloRectangulo("Negro", 3, 3);

        // Cálculo de cada objeto creado por polimorfismo
        System.out.println("\n=== Cálculos mediante polimorfismo ===");
        System.out.println("\n--- Cálculos círculo 2 ---");
        mostrarCalculo(circulo2);
        System.out.println("\n--- Cálculos rectángulo 2 ---");
        mostrarCalculo(rectangulo2);
        System.out.println("\n--- Cálculos cuadrado 2 ---");
        mostrarCalculo(cuadrado2);
        System.out.println("\n--- Cálculos triángulo rectángulo 2 ---");
        mostrarCalculo(trianguloRectangulo2);
    }
}
