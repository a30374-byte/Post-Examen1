package ejs;

import java.util.Scanner;

public class Examen_Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iPuntuacion;
        int indice = 3;
        int k;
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

        if (Examen_Ejercicio3.esPasswordValida(array, iPuntuacion)) {
            System.out.println("El password es válido");

            System.out.println("Introduce k para la rotación");
            k = sc.nextInt();
            Ejercicio_4.mostrarArray(array);

            System.out.println();

            rotarDigitosRecursivo(array, k, indice);
            Ejercicio_4.mostrarArray(array);

        }
        else {
            System.out.println("El password no es válido");
        }
    }
    public static void rotarDigitosRecursivo(char[] pass, int k, int indice) {
        if (indice < pass.length - 1) {
            pass[indice] = aChar(aDigito(pass[indice]) + (k % 9));
            rotarDigitosRecursivo(pass, k, indice + 1);
        }
    }
    static int aDigito(char caracter) {
        return caracter - '0';
    }
    static char aChar(int digito) {
        digito = digito + '0';
        return (char) digito;
    }
}
