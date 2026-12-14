package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	
	// Creamos una función que devuelva la multiplicación de dos números
	public static double multiplica(double a, double b) {
		return a * b;

	}
	
	public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        // Pedimos los números al usuario
        System.out.println("Introduce un número: ");
        double num1 = input.nextDouble();
        
        System.out.println("Introduce otro número: ");
        double num2 = input.nextDouble();
        
        // Llamamos a la función 'multiplica' usando como parametros num1 y num2
        double resultado = multiplica(num1, num2);
        
        // Mostramos por pantalla el resultado
        System.out.println("El resultado de la multiplicación es: " + resultado);
        
        input.close();

	}

}
