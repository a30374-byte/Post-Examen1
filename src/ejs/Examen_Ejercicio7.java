package ejs;

import java.util.Scanner;

public class Examen_Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iLongitud;

        System.out.println("De qué longitud será tu primer array?");
        iLongitud = sc.nextInt();
        sc.nextLine();

        char[] arr1 = new char[iLongitud];
        Ejercicio_4.introducirArray(arr1, iLongitud, sc);

        System.out.println("De qué longitud será tu segundo array?");
        iLongitud = sc.nextInt();
        sc.nextLine();

        char[] arr2 = new char[iLongitud];
        Ejercicio_4.introducirArray(arr2, iLongitud, sc);

        if (esInverso(arr1, arr2)) {
            System.out.println("Son iguales");
        }
        else {
            System.out.println("No son iguales");
        }
    }
    public static boolean esInverso(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) {
            System.out.println("Su longitud no es igual");
            return false;
        }

        int j = arr1.length - 1;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[j]) {
                System.out.printf("Array 1 (i: %d) es %c, Array 2 (i: %d) es %c", i, arr1[i], i, arr2[j]);
                return false;
            }
            j--;
        }
        return true;
    }
}
