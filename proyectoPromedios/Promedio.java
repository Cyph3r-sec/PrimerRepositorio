import java.util.Scanner;

public class Promedio {
    public static void main(String[] args){
        //invocar funcion de Scanner con la variable teclado
        Scanner teclado = new Scanner(System.in);
        //Variables de calificaciones
        System.out.print("Calificacion 1: ");
        double c1 = teclado.nextDouble();

        System.out.print("Calificacion 2: ");
        double c2= teclado.nextDouble();

        System.out.print("Calificacion 3: ");
        double c3= teclado.nextDouble();

        //operacion
        double promedio = (c1 + c2 + c3) / 3;
        //imprimir resultados
        System.out.println("Tu promedio es: " + promedio);

        //finalizamos el teclado
        teclado.close();

    }
}