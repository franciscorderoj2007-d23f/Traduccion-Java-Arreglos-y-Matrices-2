/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];
        for (int i = 0; i < numeros.length; i++) {
            int numero;
            do {
                System.out.println("Ingrese un numero positivo en posicion " + i + ":");
                numero = sc.nextInt();
            } while (numero <= 0);
            numeros[i] = numero + i;
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
        sc.close();
    }
}
