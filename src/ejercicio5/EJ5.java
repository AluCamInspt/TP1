package ejercicio5;

import java.util.Scanner;

public class EJ5 {
    /*Escribe un programa que escriba la tabla de multiplicar de cualquier número entero dado por el
    usuario, entre 1 y 10.*/
    public static void main(String[] args) {
     int numero;
     int multiplicacion;
     Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero para multiplicar:");
        numero=sc.nextInt();
        System.out.println("Tabla de multiplicar:");
        for (int i = 0; i < 10; i++) {
            multiplicacion=numero*(i+1);
            System.out.println(numero+"x"+(i+1)+"="+multiplicacion);
        }
    }
    
}
