package ejercicio4;

import java.util.Scanner;

public class EJ4 {

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Ingrese un numero: ");
            n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Ingrese un numero positivo");
            } else {
                System.out.println("Divisores de " + n + ":");

                for (int i = 1; i <= n; i++) {
                    if (n % i == 0) {
                        System.out.println(i);
                    }
                }
            }

        } while (n <= 0);
    }
}
