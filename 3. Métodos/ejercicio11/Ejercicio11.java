package ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

    // Función que muestra la tabla de multiplicar
    public static void tablaMultiplicar(int num) {

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduce un número: ");
        int numero = input.nextInt();

        tablaMultiplicar(numero);

        input.close();
    }
}

