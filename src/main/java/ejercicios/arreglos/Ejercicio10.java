/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][5];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.println("Ingrese valor en fila " + i + ", columna " + j + ":");
                matriz[i][j] = sc.nextInt() + (i * j);
            }
        }
        System.out.println("Matriz resultante:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }
}
