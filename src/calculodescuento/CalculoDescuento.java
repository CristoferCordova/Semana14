/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculodescuento;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Cristofer
 */
public class CalculoDescuento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double [] precios = {650.45, 2000.13, 3000.25};
        String [] productos ={"PLay station 5 ", "TV sony 55 pulgadas ", "TV samsung 70 pulgadas "};
        List <Double> carrito = new ArrayList<>();
        int option;
        Scanner sc = new Scanner (System.in);
        
        do {
        mostrarMenu();
         option = leerOpcion(sc);
         switch (option) {
             case (1):
                 mostrarProductos(precios, productos);
                 int optionProductos = leerOpcion(sc);
                 agregarProducto (carrito, optionProductos,precios, productos);
                 break;
             
             case (2):
                 System.out.println("Eres socio de la tienda (colocar si o no respetando minusculas): ");
                 sc.nextLine();
                 String socio = sc.nextLine(); 
                 if (socio.equals("si")) {
                           double descuento = calculoDescuento (0.15, calculoBase(carrito));
                           double base = calculoBase(carrito);
                           double netoPagar = base - descuento;
                           System.out.println("El total a pagar es " + String.format("%.2f", base));
                           System.out.println("Su descuento del 15% por ser socio " + String.format("%.2f", descuento));
                           System.out.println("valor neto a pagar " + String.format("%.2f", netoPagar)); 
                           System.out.println("Si esta de acuerdo presione 3 para salir");                }
                 
                 else {
                          double descuento = calculoDescuento (calculoBase(carrito));
                           double base = calculoBase(carrito);
                           double netoPagar = base - descuento;
                           System.out.println("El total a pagar es " + String.format("%.2f", base));
                           System.out.println("Su descuento del 10% " + String.format("%.2f", descuento));
                           System.out.println("valor neto a pagar " + String.format("%.2f", netoPagar)); 
                           System.out.println("Si esta de acuerdo presione 3 para salir");
                   
                 }
                 
                 break;
                 
             case (3): 
                 System.out.println("gracias por su compra");
                 break;
                 
             default:
                System.out.println("opción invalida");
              
         
         }
         
        } while (option != 3);
        
        sc.close();
        
        
        
        
    }
    
    public static void leerMatriz (double[] arrayPrecios, String[] arrayProductos) {
        
        for (int fila=0;  fila < arrayPrecios.length; fila++) {
         
                      System.out.println(fila+1 + " El producto " + arrayProductos[fila] + "tiene un precio de " + arrayPrecios[fila]);
         }
        }
    
    
    
   public static void mostrarMenu(){
        System.out.println("1. Agregar producto\n2. Pagar\n3. Salir\"");
        System.out.print("Seleccione una opcion: ");
    }
    
    
    
    public static void mostrarProductos (double[] arrayPrecios, String[] arrayProductos) {
            leerMatriz(arrayPrecios, arrayProductos);
            System.out.println("Escoje el producto que quiere agregar al carrito");
           
    }
    
    static int leerOpcion(Scanner sc) {
        try {
            return sc.nextInt();
        } catch (InputMismatchException e) {
            sc.nextLine(); 
            return -1; 
        }}
    
    
    static void agregarProducto (List<Double>carrito, int option, double[] arrayPrecios,String[] arrayProductos) {
        
        mostrarProductos(arrayPrecios, arrayProductos);
        carrito.add(arrayPrecios[option-1]);
    
    }
    
    static double calculoBase (List<Double>carrito) {
           double suma = 0;
           for (double precio:carrito) {
              suma += precio;  
           }    
           return suma;
    }
   
    
    static double calculoDescuento (double descuento, double base) {
      return descuento * base;
    } 
    
     static double calculoDescuento (double base) {
      return base * 0.10;
    } 
    
}
