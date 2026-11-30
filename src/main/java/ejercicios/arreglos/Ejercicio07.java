/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.println("Ingrese valor en fila " + i + ", columna " + j + ":");
                matriz[i][j] = sc.nextInt();
            }
        }
        int suma = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                suma += matriz[i][j];
            }
        }
        System.out.println("Suma total: " + suma);
        sc.close();
    }
}
