package ejercicio7;

import java.util.Scanner;

public class EJ7 {

    public static void main(String[] args) {
        final int Num_Secreto = 25;
        int intento;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Adivina el numero: ");
            intento = sc.nextInt();

            if (intento < Num_Secreto) {
                System.out.println("El numero es mayor");
            } else if (intento > Num_Secreto) {
                System.out.println("El numero es menor");
            }

        } while (intento != Num_Secreto);

        System.out.println("¡Felicitaciones! Numero adivinado");
    }

}
