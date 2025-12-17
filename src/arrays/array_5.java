package arrays;

import java.util.Scanner;

public class array_5 {
	private static Scanner teclado;

	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		int[] anios = new int[20];

		// Incializamos el teclado
		teclado = new Scanner(System.in);

		// Leer todos los años
		for (int i = 0; i < anios.length; i++) {
			anios[i] = leerEdad();
		}

		imprimirEdad(anios);

		// Cerramos el teclado
		teclado.close();
	}

	/**
	 * 
	 * @param teclado
	 * @return
	 */
	public static int leerEdad() {

		int edad;
		do {
			System.out.print("Introduce edad (18-35): ");
			edad = Integer.parseInt(teclado.nextLine());
			
			if(edad < 18 || edad > 35) {
				System.out.println("Edad erronea. Intentalo de nuevo.");
			}
			
		} while (edad < 18 || edad > 35);

		return edad;
	}

	/**
	 * 
	 * @param adinak
	 * @return
	 */
	public static double calcularMedia(int[] adinak) {
		int suma = 0;
		for (int i = 0; i < adinak.length; i++) {
			suma += adinak[i];
		}
		return (double) suma / adinak.length;
	}

	/**
	 * 
	 * @param adinak
	 */
	public static void imprimirEdad(int[] adinak) {
		System.out.println("\nEdades de los alumnos:");
		for (int i = 0; i < adinak.length; i++) {
			System.out.println("Alumno " + (i + 1) + ": " + adinak[i] + " años");
		}

		double media = calcularMedia(adinak);
		System.out.printf("Edad media: %.2f años\n", media);

	}

}
