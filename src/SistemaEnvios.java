import java.util.Scanner;

public class SistemaEnvios {
    public static void main(String[] args) {
        System.out.println("*** Sistema de3 Envios *** ");

        final var tarifaNacional = 10.0;
        final var tarifaInternacional = 20.0;

        var consola = new Scanner(System.in);

        System.out.print("Ingresa el destino del paquete ( nacional / internacional ): ");
        var destino = consola.nextLine();
        System.out.print("Ingresa el peso del paquete (en Kg): ");
        var pesoPaquete = Double.parseDouble(consola.nextLine());

        Double costoEnvio = switch (destino) {
            case "nacional" -> pesoPaquete * tarifaNacional;
            case "internacional" -> pesoPaquete * tarifaInternacional;
            default -> {
                System.out.println("Destino no valido. Ingresa nacional / Internacional");
                yield null;
            }
        };

        if(costoEnvio!= null ){
            System.out.printf("El costo de envio es: $%.2f ", costoEnvio);
        }
    }
}
