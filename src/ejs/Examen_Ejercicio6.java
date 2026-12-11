package ejs;

import java.util.Scanner;

public class Examen_Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iLongitud;

        System.out.println("Cual va a ser la longitud de tu array?");
        iLongitud = sc.nextInt();

        int[] arr1 = new int[iLongitud];
        Examen_Ejercicio5.introducirArray(sc, arr1);

        System.out.println("Cual va a ser la longitud de tu segundo array?");
        iLongitud = sc.nextInt();

        int[] arr2 = new int[iLongitud];
        Examen_Ejercicio5.introducirArray(sc, arr2);

        if (iguales(arr1, arr2)) {
            System.out.println("Los arrays son iguales");
        }
        else {
            System.out.println("Los arrays no son iguales");
        }

    }
    public static boolean iguales(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            System.out.println("Su longitud no es igual");
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                System.out.printf("Array 1 (i: %d) es %d, Array 2 (i: %d) es %d", i, arr1[i], i, arr2[i]);
                System.out.println();
                return false;
            }
        }
        return true;
    }
}
