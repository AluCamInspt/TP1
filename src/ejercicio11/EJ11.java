package ejercicio11;

import java.util.Scanner;

public class EJ11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binario;
        System.out.print("Ingrese un numero binario: ");
        binario = sc.nextInt();
        int decimal = 0;
        int potencia = 1;
        int digito;
        while (binario > 0) {

            digito = binario % 10;
            if (digito != 0 && digito != 1) {
                System.out.println("Numero no binario");
                return;
            } else {
                decimal += digito * potencia;

                potencia *= 2;
                binario /= 10;
            }

        }

        System.out.println("Equivalente decimal: " + decimal);
    }

}
