package ejercicio6;

import java.util.Scanner;

public class EJ6 {

    public static void main(String[] args) {
    /*Escribe un programa que calcule la suma de todos los números múltiplos de 5 comprendidos entre
      dos enteros positivos leídos por teclado*/
    Scanner sc = new Scanner(System.in);

        int num1;
        int num2;
        int suma = 0;
        System.out.print("Ingrese el primer numero: ");
        num1 = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        num2 = sc.nextInt();
        
        if (num1 > num2) {
            int aux = num1;
            num1 = num2;
            num2 = aux;
        }

       

        for (int i = num1; i <= num2; i++) {
            if (i % 5 == 0) {
                suma += i;
            }
        }

        System.out.println("La suma de los multiplos de 5 es: " + suma);
    }
    
}
