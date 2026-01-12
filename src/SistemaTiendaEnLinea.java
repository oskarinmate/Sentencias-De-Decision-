import java.util.Scanner;

public class SistemaTiendaEnLinea {
    public static void main(String[] args) {
        var consola = new Scanner(System.in);

        System.out.println("*** Tienda en linea con descuentos *** ");

        System.out.print(" Cual fue el monto de su compra? ");
        var monto = Double.parseDouble(consola.nextLine());
        System.out.print("Eres miembro de la tienda? ");
        var esMiembro = Boolean.parseBoolean(consola.nextLine());
        var descuento = 0.0;
        var totalConDescuento = 0.0;
        
        if (monto >= 1000 && esMiembro == true){
            descuento = monto * 0.10;
            totalConDescuento = monto - descuento;
            System.out.println(" \n Felicidades, has obtenido un descuento del 10%");
            System.out.printf("""
                    Monto de la compra: $%.2f
                    Monto del descuento: $%.2f
                    Monto final de la compra con el descuento: $%.2f
                    """,monto,descuento,totalConDescuento);
        } else if (esMiembro == true && monto<1000) {
            descuento = monto * 0.05;
            totalConDescuento = monto - descuento;
            System.out.println("\nFelicidades, has obtenido un descuento del 5%");
            System.out.printf("""
                    Monto de la compra: $%.2f
                    Monto del descuento: $%.2f
                    Monto final de la compra con el descuento: $%.2f
                    """,monto,descuento,totalConDescuento);
        }
        else{
            System.out.println("\nNo obtienes descuento :(  .....");
            System.out.printf("""
                    Monto de la compra: $%.2f
                    """,monto);
        }
    }
}
