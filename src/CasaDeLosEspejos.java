import java.util.Scanner;

public class CasaDeLosEspejos {
    public static void main(String[] args) {
        System.out.println("*** Bienvenido a la Casa de los Espejos ***");

        var consola = new Scanner(System.in);

        System.out.println("Cual es tu edad?  ");
        var edad = Integer.parseInt(consola.nextLine());

        System.out.println("Tienes miedo a la oscuridad ?  ");
        var tienesMiedoOscuridad = Boolean.parseBoolean(consola.nextLine());

        if (!tienesMiedoOscuridad && edad >= 10 ){
            System.out.println("Puedes entrar a la casa de los Espejos ");
        }
        else{
            System.out.println("Lo siento, la Casa de los Espejos podria darte miedo");
        }
    }
}
