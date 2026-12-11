package ejs;

import java.util.Scanner;

public class Ejercicio_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iLongitud;
        String strInput;
        char char1;
        char char2;

        System.out.println("De qué longitud será tu array?");
        iLongitud = sc.nextInt();
        sc.nextLine();

        char[] letras = new char[iLongitud];
        introducirArray(letras, iLongitud, sc);

        System.out.println("Pasame dos caracteres, sin espaciado (ej. ab)");
        strInput = sc.nextLine();

        char1 = strInput.charAt(0);
        char2 = strInput.charAt(1);

        mostrarArray(letras);
        System.out.println();
        sustituirCaracter(letras, char1, char2);
        mostrarArray(letras);

    }
    public static void sustituirCaracter(char[] letras, char viejo, char nuevo) {
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == viejo) {
                letras[i] = nuevo;
            }
        }
    }
    public static void mostrarArray(char[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%c", array[i]);
        }
    }
    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%d", array[i]);
        }
    }
    public static void introducirArray(char[] array, int longitud, Scanner sc) {
        String strArray;

        do {
            System.out.println("Pasame un string para que sea nuestro array.");
            strArray = sc.nextLine();
        } while (strArray.length() != longitud);


        for (int i = 0; i < longitud; i++) {
            array[i] = strArray.charAt(i);
        }
    }
}
