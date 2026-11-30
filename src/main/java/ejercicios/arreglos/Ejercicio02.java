/**
 * @author Francisco Leandro Cordero Jimenez
 */
package ejercicios.arreglos;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese numero " + (i + 1) + ":");
            numeros[i] = Double.parseDouble(sc.next().replace(',', '.'));
            suma += numeros[i];
        }
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + suma / numeros.length);
        sc.close();
    }
}
