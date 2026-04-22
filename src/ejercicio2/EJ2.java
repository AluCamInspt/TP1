
package ejercicio2;

import java.util.Scanner;

/*Escribe un programa que tome un año introducido por el usuario y diga si es bisiesto o no. Recuerda
que los años múltiplos de 4 son bisiestos, excepto aquellos que son múltiplos de 100 y no lo son de
400. Es decir el año 2000 si es bisiesto, pero no lo son el 1990 ni el 2100.
 */
public class EJ2 {

    public static void main(String[] args) {
        int anio;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un año: ");
        anio = sc.nextInt();

        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            System.out.println("El año es bisiesto");
        } else {
            System.out.println("El año no es bisiesto");
        }
    }
}
