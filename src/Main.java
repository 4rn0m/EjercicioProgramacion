import java.util.Scanner;

public class Main {


     static void main(String[] args){
         Scanner in = new Scanner(System.in);

         // Ejercicio 1

         System.out.println("Hola Mundo");

         //Ejercicio 2

         int num = 1;
         double num2 = 2.4;
         boolean bool = true;

         //Ejercicio 3

         System.out.print("Introduzca importe de la factura: ");
         double precio = in.nextDouble();
         double precioTotal = precio+precio*0.21;
         System.out.printf("El precio con IVA es " + "%.2f", precioTotal);

         //Ejercicio 4

         System.out.print("Introduzca la nota: ");
         int nota = in.nextInt();
         if(nota >= 5){
         System.out.println("Aprobado");
         } else {
         System.out.println("Suspenso");
}
         //Ejercicio 5

         for(int i = 1; i<=100;i++){
             System.out.print(i);
         }

         //Ejercicio 6

         //Ejercicio 7
         for(int i = 10; i>=1;i--){
             System.out.print(i);
         }
    }
}