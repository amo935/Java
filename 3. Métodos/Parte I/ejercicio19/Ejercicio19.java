package ejercicio19;

import java.util.Scanner;

public class Ejercicio19 {

    // Función que comprueba la ecuación de Pitágoras
    public static boolean esPitagoras(int a, int b, int c) {
        return (a * a + b * b) == (c * c);
    }

    public static void main(String[] args) {
    	
    	int x, y, z;
    	
    	System.out.println("Ecuación de Pitágoras: x ² + y ² = z ²");

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el valor de x: ");
        x = teclado.nextInt();

        System.out.print("Introduce el valor de y: ");
        y = teclado.nextInt();

        System.out.print("Introduce el valor de z: ");
        z = teclado.nextInt();

        if (esPitagoras(x, y, z)) {
            System.out.println("Los valores son iguales.");
        } 
        
        else {
            System.out.println("Los valores no son iguales.");
        }

        teclado.close();
    }
}
