package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	    // Creamos una función que indica si un número es negativo, cero o positivo
	    public static int dimeSigno(int a) {
	        if (a < 0) {
	            return -1;
	        } 
	        
	        else if (a > 0) {
	            return 1;
	        } 
	        
	        else {
	            return 0;
	        }
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);
	        
	        // Pedimos un número al usuario
	        System.out.print("Introduce un número entero: ");
	        int num = teclado.nextInt();
	        
	        // Llamamos a la función con el valor obtenido
	        int resultado = dimeSigno(num);
	        
	        /* Mostrará por pantalla un mensaje u otro dependiendo si se cumplen las 
	        condiciones o no */
	        if (resultado == -1) {
	            System.out.println("El número es negativo.");
	        } 
	        
	        else if (resultado == 1) {
	        	System.out.println("El número es positivo.");
	        } 
	        
	        else {
	            System.out.println("El número es cero.");
	        }
	
	        teclado.close();
    	}
	}
