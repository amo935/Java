package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

    // Creamos una función que devuelve el menor de dos números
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
        
        // Pedimos los números al usuario
        System.out.print("Introduce un número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce otro número: ");
        int num2 = teclado.nextInt();
        
        // Llamamos a la función 'minimo' usando como parametros num1 y num2
        int resultado = minimo(num1, num2);
        
        // Mostramos por pantalla el número menor
        System.out.println("El menor es: " + resultado);

        teclado.close();
    }
}


