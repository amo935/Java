package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	
	// Creamos una función para devolver que el valor es mayor o igual a 18 
	public static boolean esMayorEdad(int a) {
		return a >= 18;

	}

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		// Pedimos la edad al usuario
        System.out.print("Introduce tu edad: ");
        int edad = input.nextInt();

        /* Mostrará por pantalla un mensaje u otro dependiendo si se cumple la 
        condición o no */ 
        if (esMayorEdad(edad)) {
            System.out.println("Eres mayor de edad.");
        } 
        
        else {
            System.out.println("No eres mayor de edad.");
        }

        input.close();

	}

}
