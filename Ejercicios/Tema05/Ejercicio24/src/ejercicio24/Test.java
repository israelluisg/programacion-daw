package ejercicio24;

/**
 *
 * Programa que crea un producto fresco, uno refrigerado y uno congelado
 * mediante sus constructores y muestra sus datos por pantalla.
 *
 * @author israel
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo los objetos con datos mediante constructores
        ProductoFresco productoFresco = new ProductoFresco("15/12/2026", "001", 
                "28/11/2026", "España");
        
        ProductoRefrigerado productoRefrigerado = new ProductoRefrigerado("20/12/2026", 
                "002", "174");
        
        ProductoCongelado productoCongelado = new ProductoCongelado("30/11/2027", 
                "003", -18.0);
        
        // Muestro la información de los objetos creados
        System.out.println("--- Producto fresco ---");
        System.out.println(productoFresco);
        
        System.out.println("\n--- Producto refrigerado ---");
        System.out.println(productoRefrigerado);
        
        System.out.println("\n--- Producto congelado ---");
        System.out.println(productoCongelado);
    }
}