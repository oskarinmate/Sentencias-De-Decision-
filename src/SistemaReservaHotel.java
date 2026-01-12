import java.util.Scanner;

public class SistemaReservaHotel {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Reserva de Hotel *** ");

        final var HAS_VISTA_MAR = 190.50;
        final var DONTHAS_VISTA_MAR = 150.50;

        var consola = new Scanner(System.in);

        //Pedimos los datos
        System.out.print("Nombre del Cliente: ");
        var nombreCliente = consola.nextLine();
        System.out.print("Dias de estadia: ");
        var diasEstadia = Integer.parseInt(consola.nextLine());
        System.out.print("Con vista al mar? (true / false): ");
        var vistaMar = Boolean.parseBoolean(consola.nextLine());

        // Calcular el costo total de la estadia
        var costoTotal = (!vistaMar) ?   DONTHAS_VISTA_MAR * diasEstadia : HAS_VISTA_MAR * diasEstadia;


        System.out.printf("""
                %n_________Detalles de la Reservacion _________
                "Cliente: %s 
                Dias de estadia: %d
                Costo total: $%.2f  
                Habitacion con vista al mar:  %s
                """,nombreCliente,diasEstadia,costoTotal,vistaMar? "Si :)" : "No :(");

    }
}
