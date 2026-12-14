package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

    // Función que devuelve el menor de dos números
    public static int minimo(int a, int b) {
        if (a < b) {
            return a;
        } 
        
        else {
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        System.out.print("Introduce el tercer número: ");
        int num3 = teclado.nextInt();

        // Comparamos primero los dos primeros números
        int menor = minimo(num1, num2);

        // Comparamos el resultado con el tercer número
        menor = minimo(menor, num3);

        System.out.println("El número más pequeño es: " + menor);

        teclado.close();
    }

}
