package ejercicio10;

import java.util.Scanner;

public class EJ10 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int horas;
    double tarifa;
    double sueldo;
        for (int i = 1; i <= 5; i++) {
            System.out.println("Empleado " + i);

            System.out.print("Horas trabajadas: ");
            horas = sc.nextInt();

            System.out.print("Tarifa por hora: ");
            tarifa = sc.nextDouble();

            if (horas <= 40) {
                sueldo = horas * tarifa;
            } else {
                sueldo = (40 * tarifa) + ((horas - 40) * tarifa * 1.5);
            }

            System.out.println("Sueldo bruto: " + sueldo);
            System.out.println("----------------------");
        }
    }
    
}
