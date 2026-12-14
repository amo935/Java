package ejercicio15;

public class Ejercicio15 {

    // Función que calcula la suma de un array
    public static int sumaArray(int[] numbers) {
        int suma = 0;

        for (int i = 0; i < numbers.length; i++) {
            suma = suma + numbers[i];
        }

        return suma;
    }

    // Función que calcula la media de un array
    public static double mediaArray(int[] numeros) {
        return (double) sumaArray(numeros) / numeros.length;
    }

    public static void main(String[] args) {

        int[] listadoNumeros = new int[50];

        // Rellenar el array con números del 50 al 99
        for (int i = 0; i < listadoNumeros.length; i++) {
        	listadoNumeros[i] = i + 50;
        }

        // Calcular la suma y la media
        int suma = sumaArray(listadoNumeros);
        double media = mediaArray(listadoNumeros);

        // Mostrar los resultados
        System.out.println("La suma total es: " + suma);
        System.out.println("La media es: " + media);
    }
}

