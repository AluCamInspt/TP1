package ejercicio1;

import java.util.Scanner;

/*Escribe un programa que tome 3 números enteros introducidos por el usuario mediante el teclado y
determine cuántos de dichos números son diferentes, el promedio, la suma de todos, el producto del
mayor por el menor y si el número restante es divisible por 3.*/
public class EJ1 {

    public static void main(String[] args) {
        int[] numero = new int[3];
        int suma;
        int promedio;
        int distintos = 0;
        int mayor = 0;
        int menor = 0;
        int producto;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese tres numeros enteros:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Numero " + (i + 1) + ":");
            numero[i] = sc.nextInt();
        }

        suma = numero[0] + numero[1] + numero[2];
        System.out.println("Suma:" + suma);
        promedio = suma / 3;
        System.out.println("Promedio:" + promedio);

        if (numero[0] == numero[1] && numero[1] == numero[2]) {
            distintos = 0;
        } else if (numero[0] != numero[1] && numero[0] != numero[2] && numero[1] != numero[2]) {
            distintos = 3;
        } else {
            distintos = 2;
        }
        System.out.println("Cantidad de numeros distintos: " + distintos);
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                mayor = numero[i];
            } else if (mayor < numero[i]) {
                mayor = numero[i];
            }
        }
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                menor = numero[i];
            } else if (menor > numero[i]) {
                menor = numero[i];
            }
        }
        System.out.println("Numero menor:" + menor);
        System.out.println("Numero mayor:" + mayor);
        producto=menor*mayor;
        System.out.println("Producto entre ambos:" + producto);
        if (mayor % 3 == 0) {
            System.out.println("Producto divisible por 3");
        } else {
            System.out.println("Producto no divisible por 3");
        }
    }
}
