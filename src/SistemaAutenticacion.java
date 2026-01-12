import java.util.Scanner;

public class SistemaAutenticacion {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Autenticacion de Usuarios *** ");

        final var usuario = "gael mayen";
        final var password = "1234";

        var consola = new Scanner(System.in);

        System.out.print("Ingresa tu usuario: ");
        var autenticacionUsurario = consola.nextLine().trim();
        System.out.print("Ingresa tu password: ");
        var autenticacionPassword = consola.nextLine().trim();

        var mensajeAutenticacion = switch (autenticacionUsurario){
            case usuario -> {
                if(password.equals(autenticacionPassword)){
                    yield "Bienvenido al sistema";
                }
                else{
                    yield "password incorrecto";
                }
            }
            default -> {
                if (password.equals(autenticacionPassword)){
                    yield "usuario incorrecto... ";
                }
                else{
                    yield "Usuario y password incorrectos, favor de corregir";
                }
            }
        };

        System.out.println(mensajeAutenticacion);

    }
}
