import java.util.Scanner;

public class IdentificadorEstacionDelAnio {
    public static void main(String[] args) {
        System.out.println("*** Identificador Estacion Del Año ***");
        var consola = new Scanner(System.in);

        System.out.print("Ingresa el numero del mes (1-12):  ");
        var numero = Integer.parseInt(consola.nextLine());

        var estacion = switch(numero){
            case 1,2,12 -> "Invierno";
            case 3,4,5 -> "Primavera";
            case 6,7,8 -> "Verano";
            case 9,10,11 -> "Otonio ";
            default -> "Estacion desconocida";
        };
        System.out.println("La estacion del año correspondiente es " + estacion);
    }
}
