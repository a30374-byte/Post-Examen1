package ejs;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Examen_Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iPuntuacion = 0;
        char[] array = new char[10];

        Examen_Ejercicio1.introducirArray(array, sc);

        if (Examen_Ejercicio1.tieneFormatoPassword(array)) {
            System.out.println("Tiene formato password");
        }
        else {
            System.out.println("No tiene formato password");
        }

        iPuntuacion = calcularPuntuacion(array);
        System.out.printf("La puntuación del password es %d", iPuntuacion);
    }
    public static int calcularPuntuacion(char[] array) {
        int iTotal = 0;

        for (int i = 3; i < array.length - 1; i++) {
            iTotal = iTotal + (aDigito(array[i]) * (i - 2));
        }

        return iTotal;
    }
    static int aDigito(char caracter) {
        return caracter - '0';
    }
}
