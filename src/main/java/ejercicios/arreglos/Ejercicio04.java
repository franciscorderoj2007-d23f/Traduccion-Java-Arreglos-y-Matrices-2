/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[20];
        int pares = 0, impares = 0, sumaPares = 0, sumaImpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese numero " + (i + 1) + ":");
            numeros[i] = sc.nextInt();
            if (numeros[i] % 2 == 0) {
                pares++;
                sumaPares += numeros[i];
            } else {
                impares++;
                sumaImpares += numeros[i];
            }
        }
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);
        sc.close();
    }
}
