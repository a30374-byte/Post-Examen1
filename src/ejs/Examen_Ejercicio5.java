package ejs;

import java.util.Scanner;

public class Examen_Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iLongitud;

        System.out.println("De qué longitud es tu array?");
        iLongitud = sc.nextInt();

        int[] v = new int[iLongitud];
        int[] reVersed;

        introducirArray(sc, v);

        Ejercicio_4.mostrarArray(v);
        System.out.println();

        reVersed = reverse(v);
        Ejercicio_4.mostrarArray(reVersed);
    }
    public static void introducirArray(Scanner sc, int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("Introduce el caracter para el valor %d%n", i);
            array[i] = sc.nextInt();
        }
    }
    public static int[] reverse(int[] v) {
        int[] reVersed = new int[v.length];
        int j = v.length - 1;

        for (int i = 0; i < v.length; i++) {
            reVersed[i] = v[j];
            j--;
        }

        return reVersed;
    }
}
