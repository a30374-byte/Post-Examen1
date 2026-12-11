package ejs;

import java.util.Scanner;

public class Examen_Ejercicio3 {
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

        iPuntuacion = Examen_Ejercicio2.calcularPuntuacion(array);
        System.out.printf("La puntuación del password es %d", iPuntuacion);

        if (esPasswordValida(array, iPuntuacion)) {
            System.out.println("El password es válido");
        }
        else {
            System.out.println("El password no es válido");
        }

    }
    public static boolean esPasswordValida(char[] array, int puntuacion) {
        switch (puntuacion % 8) {
            case 0:
                return array[9] == '@';
            case 1:
                return array[9] == '#';
            case 2:
                return array[9] == '$';
            case 3:
                return array[9] == '%';
            case 4:
                return array[9] == '&';
            case 5:
                return array[9] == '!';
            case 6:
                return array[9] == '?';
            case 7:
                return array[9] == '*';
            default:
                return false;
        }
    }
}
