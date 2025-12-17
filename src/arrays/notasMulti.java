package arrays;

import java.util.Scanner;

public class notasMulti {

	public static void main(String[] args) {
		
		String[] estudiantes = new String[5];
		double[] notasRedes = new double [5];
		double[] notasBasesdatos = new double [5];
		double[] notasProgram = new double[5];
		
	}
	/*
	 * Inicializamos teclado
	 *
	 */
	Scanner teclado = new Scanner(System.in);
	

 /*
  * Cargar array con nombre y apellidos de los estudiantes
  */
	public static void  nomyapellidos(){
		System.out.println("Ingresar nombre y apellidos de alumno:" );
		   for (String = 0; i < estudiantes().length; i++);
			nomyapellidos[i] = leernomyapellidos ();
				
	}
	public static double notasRedes() {

		double notasRedes;
		do {
			System.out.print("Introduce nota (0-10): ");
			notasRedes = Integer.parsedouble(teclado.nextLine());
			
			if(notasRedes < 0 || notasRedes > 10) {
				System.out.println("Nota errónea. Intentalo de nuevo.");
			}
			
		} while (notasRedes < 0 || notasRedes > 10);

		return notasRedes;
	}
	public static double notasBasesdatos() {

		double notasBasesdatos;
		do {
			System.out.print("Introduce nota (0-10): ");
			notasBasesdatos = Integer.parsedouble(teclado.nextLine());
			
			if(notasBasesdatos < 0 || notas > 10) {
				System.out.println("Nota errónea. Intentalo de nuevo.");
			}
			
		} while (notasRedes < 0 || notasRedes > 10);

		return notasRedes;
	}
		
		
	
		
		
		
		
		
	}

