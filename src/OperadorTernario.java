public class OperadorTernario {
    public static void main(String[] args) {
        System.out.println("*** Operador Ternario ***");
        // Sintaxis
        // condicion ? exp1 : expr2

        // determinar si un numero es par o no
        var numero = 4;
        var resultado = (numero % 2 == 0) ? "Par" : "Impar";
        System.out.println("El numero "+ numero + " es "+ resultado);

        //calcular si es mayor de edad
        var edad = 18;
        var mensaje = (edad >=18)? "Es mayor de edad " : "No es mayor de edad " ;
        System.out.println("Tienes "+ edad + ", "+ mensaje);

        //Valor positivo, negativo o cero
        numero = 0;
        resultado = (numero > 0) ? "Positivo " : (numero < 0 ) ? "Negativo" : "Cero";
        System.out.println("El numero es "+ numero + " es "+ resultado);



    }
}
