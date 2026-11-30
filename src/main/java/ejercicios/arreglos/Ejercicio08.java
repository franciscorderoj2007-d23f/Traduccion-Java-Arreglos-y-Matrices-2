/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio08 {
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
        System.out.println("Diagonal principal:");
        for (int i = 0; i < 4; i++) {
            System.out.println(matriz[i][i]);
            suma += matriz[i][i];
        }
        System.out.println("Suma de la diagonal: " + suma);
        sc.close();
    }
}
