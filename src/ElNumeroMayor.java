import java.util.Scanner;

public class ElNumeroMayor {
    public static void main(String[] args) {
        System.out.println("*** El mayor de 2 Numeros... *** ");

        var consola =  new Scanner(System.in);

        System.out.print("Proporciona el primer numero: ");
        var num1 = Double.parseDouble(consola.nextLine());
        System.out.print("Proporciona el segundo numero: ");
        var num2 = Double.parseDouble(consola.nextLine());

        var numeroMayor = (num1>num2) ? num1 : num2;
        if (num1 == num2){
            System.out.println("Los numeros son iguales....");
        }else{
            System.out.println("El numero mayor es = " + numeroMayor);
        }


    }
}
