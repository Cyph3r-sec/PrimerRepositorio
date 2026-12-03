import java.util.Scanner;

public class edad {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Cuantos años tienes? ");
        int edad = teclado.nextInt();

        //Condicional
        if (edad >= 18){
            System.out.println("Eres mayor de edad. ");
        }else {
            System.out.println("Eres menor de edad. ");
        }

        teclado.close();
    }
}