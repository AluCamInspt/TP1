package ejercicio8;

import java.util.Scanner;

public class EJ8 {
    public static void main(String[] args) {
        int N;
        int suma = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        N = sc.nextInt();

        int num;
        int menor = Integer.MAX_VALUE;
        int mayor = Integer.MIN_VALUE;

        int[] numeros = new int[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Ingrese numero: ");
            num = sc.nextInt();
            numeros[i] = num;

            if (num < menor) {
                menor = num;
            }
            if (num > mayor) {
                mayor = num;
            }
        }

        for (int i = 0; i < N; i++) {
            if (numeros[i] > menor && numeros[i] < mayor) {
                suma += numeros[i];
            }
        }

        System.out.println("Menor: " + menor);
        System.out.println("Mayor: " + mayor);
        System.out.println("Suma de los intermedios: " + suma);
    }
    
}
