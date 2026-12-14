package ejercicio16;

import java.util.Scanner;

public class Ejercicio16 {

    public static void rellenarArray(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 100);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Indica la cantidad de números a mostrar: ");
        int tamano = input.nextInt();

        int[] numeros = new int[tamano];

        rellenarArray(numeros);

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
        
        input.close();
    }
}

