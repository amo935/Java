package ejercicio17;

import java.util.Scanner;

public class Ejercicio17 {

    // Función que comprueba si un número es primo
    public static boolean esPrimo(int num) {

        if (num <= 1) {
            return false;
        }

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        System.out.print("Introduce un número (0 para terminar): ");
        numero = teclado.nextInt();

        while (numero != 0) {

            if (esPrimo(numero)) {
                System.out.println("El número es primo.");
            } 
            
            else {
                System.out.println("El número no es primo.");
            }

            System.out.print("Introduce otro número (0 para terminar): ");
            numero = teclado.nextInt();
        }

        teclado.close();
    }
}

