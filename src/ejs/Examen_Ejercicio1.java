package ejs;

import java.util.Scanner;

public class Examen_Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] array = new char[10];

        introducirArray(array, sc);

        if (tieneFormatoPassword(array)) {
            System.out.println("Tiene formato password");
        }
        else {
            System.out.println("No tiene formato password");
        }
    }
    public static void introducirArray(char[] array, Scanner sc) {
        String strArray;

        do {
            System.out.println("Pasame un string para que sea nuestro array.");
            strArray = sc.nextLine();
        } while (strArray.length() != 10);


        for (int i = 0; i < strArray.length(); i++) {
            array[i] = strArray.charAt(i);
        }
    }

    public static boolean tieneFormatoPassword(char[] array) {
        for (int i = 0; i < array.length; i++) {
            switch (i) {
                case 0, 1:
                    if (!esLetraMayuscula(array[i])) {
                        return false;
                    }
                    break;
                case 2:
                    if (array[i] != '-') {
                        return false;
                    }
                    break;
                case 3, 4, 5, 6, 7, 8:
                    if (!esDigito(array[i])) {
                       return false;
                    }
                    break;
                case 9:
                    if (!esSimboloControl(array[i])) {
                        return false;
                    }
                    break;
            }
        }
        return true;
    }
    static boolean esLetraMayuscula(char caracter) {
        return 'A' <= caracter && caracter <= 'Z';
    }
    static boolean esDigito(char caracter) {
        return '0' <= caracter && caracter <= '9';
    }
    static boolean esSimboloControl(char caracter) {
        char[] simbolos = { '@', '#', '$', '%', '&', '!', '?', '*'};
        for (int i = 0; i < simbolos.length; i++) {
            if (simbolos[i] == caracter) return true;
        }
        return false;
    }
}
