/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];
        int posMayor = 0, posMenor = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese numero " + (i + 1) + ":");
            numeros[i] = sc.nextInt();
            if (numeros[i] > numeros[posMayor]) {
                posMayor = i;
            }
            if (numeros[i] < numeros[posMenor]) {
                posMenor = i;
            }
        }
        System.out.println("Mayor: " + numeros[posMayor]);
        System.out.println("Menor: " + numeros[posMenor]);
        System.out.println("Posicion del mayor: " + posMayor);
        System.out.println("Posicion del menor: " + posMenor);
        sc.close();
    }
}
