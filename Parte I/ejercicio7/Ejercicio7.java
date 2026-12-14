package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {
	
	public static double perimetroRectangulo(double ancho, double alto) {
		return (2 * ancho + 2 * alto);

	}

	public static double areaRectangulo(double a, double b) {
		return a * b;

	}
	
	public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        // Pedimos los números al usuario
        System.out.println("Introduce un número: ");
        double num1 = input.nextDouble();
        
        System.out.println("Introduce otro número: ");
        double num2 = input.nextDouble();
        
        /* Llamamos a la función 'area' y 'perimetro' usando como parametros 
        num1 y num2*/
        double resultadoPerimetro = perimetroRectangulo(num1, num2);
        double resultadoArea = areaRectangulo(num1, num2);
        
        // Mostramos por pantalla el resultado
        System.out.println("Perímetro: " + resultadoPerimetro);
        System.out.println("Área: " + resultadoArea);
        
        input.close();

	}

}
