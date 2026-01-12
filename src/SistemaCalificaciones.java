import java.util.Scanner;

public class SistemaCalificaciones {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Calificaciones ***");

        var consola = new Scanner(System.in);

        System.out.println("Convierte la calificacion en una letra...");
        System.out.print("Ingresa la calificacion: ");
        var calificacion = Double.parseDouble(consola.nextLine());
        var calificacionLetra = "";
        if (calificacion >= 9 && calificacion == 10)
            calificacionLetra = "A";
        else if (calificacion >= 8 && calificacion < 9)
            calificacionLetra = "B";
        else if (calificacion >= 7 && calificacion < 8)
            calificacionLetra = "B";
        else if (calificacion >= 6 && calificacion < 7)
            calificacionLetra = "B";
        else if (calificacion >= 0 && calificacion < 6)
            calificacionLetra = "B";
        else
            calificacionLetra = "Calificacion incorrecta";

        System.out.printf("Calificacion %.1f es equivalente a %s",
                calificacion,calificacionLetra);
    }
}
