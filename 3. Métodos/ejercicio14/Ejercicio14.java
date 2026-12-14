package ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

    // Función que muestra el triángulo
    public static void triangulo(char caracter, int lineas) {

        for (int i = 1; i <= lineas; i++) {

            // Imprimir espacios para centrar el triángulo
            for (int j = 1; j <= lineas - i; j++) {
                System.out.print(" ");
            }

            // Imprimir los caracteres
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(caracter);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduce un carácter: ");
        char letra = input.next().charAt(0);

        System.out.print("Introduce el número de líneas: ");
        int lineas = input.nextInt();

        triangulo(letra, lineas);

        input.close();
    }
}


