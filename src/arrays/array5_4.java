package arrays;

 import java.util.Scanner;

 public class array5_4 {
	 Scanner teclado = new Scanner(System.in);
	
 public static void main(String[] args) {

        String[] nombres = ArrayNombres();
        double[] notas = ArrayNotas();

        mostrarTodosDatos(nombres, notas);

        double[] estadisticas = calculoDatos(notas);

        mostrarEstadisticas(nombres, estadisticas);
    }

    
/*
 * nombres
 */
    
   public static String[] ArrayNombres() {

        String[] nombres = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce nombre y apellidos del alumno " + i + ": ");
            nombres[i] = teclado.nextLine();
        }

        return nombres;
    }

    
/*
 * notas
 */
   
   public static double[] ArrayNotas() {
        double[] notas = new double[10];

        for (int i = 0; i < 10; i++) {

         double nota;
         do {
           System.out.print("Introduce la nota del alumno " + i + " (0-10): ");
           nota = teclado.nextDouble();
           } while (nota < 0 || nota > 10);

           notas[i] = nota;
        }

        return notas;
 
    }


/*
 * Alumnos y notas
 */

   public static void mostrarTodosDatos(String[] nombres, double[] notas) {

        System.out.println("Lista de Alumnos:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i] + " - " + notas[i]);
        }
    }

   
   
/*
 * Calcular media, nota máxima, nota mínima
 */
    public static double[] calculoDatos(double[] notas) {

        double suma = 0;
        double max = -1, min = 11;
        int posMax = 0, posMin = 0;

        for (int i = 0; i < notas.length; i++) {

            double n = notas[i];
            suma += n;

            if (n >= max) {   
                max = n;
                posMax = i;
            }

            if (n <= min) {   
                min = n;
                posMin = i;
            }
        }

        double media = suma / notas.length;

        return new double[] {media, max, posMax, min, posMin};
    }

    
    
/*
 * estadística
 */
    public static void mostrarEstadisticas(String[] nombres, double[] datos) {

        System.out.println("ESTADÍSTICAS:");
        System.out.println("Media de la clase: " + datos[0]);
        System.out.println("Nota máxima: " + datos[1] + " (Alumno: " + nombres[(int)datos[2]] + ")");
        System.out.println("Nota mínima: " + datos[3] + " (Alumno: " + nombres[(int)datos[4]] + ")");
    }


 
    
 
	}


