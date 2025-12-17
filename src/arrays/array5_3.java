package arrays;

import java.util.Random;

public class array5_3 {

	public static void main(String[] args) {
		
		int[] tabla = cargarTabla(20, 1, 9);
        mostrarTabla(tabla);
        mostrarFrecuencias(tabla);        
    }

	
/*
 * Cargar tabla
 */
    public static int[] cargarTabla(int tamaño, int valorMin, int valorMax) {

        Random elemento = new Random();
        int[] tabla = new int[tamaño];

        for (int i = 0; i < tamaño; i++) {
            tabla[i] = elemento.nextInt();
        }
        return tabla;
    }    
    
/*
 * Muestra array tabla
 */
    
    
    public static void mostrarTabla(int[] tabla) {
       int numtabla = 0;
        System.out.println("Contenido de la tabla:");
        for (int i=0; i < tabla.length; i++) {
             System.out.println(tabla[i]);
        }
    }
      
    

    
/*
 * Muestra frecuencias
 */

     public static void mostrarFrecuencias(int[] tabla) {

        int[] freq = new int[9];
                                    
        System.out.println("Frecuencias:");

        for (int i = 1; i < tabla.length; i++) {
        	
            System.out.println(i + "  " + freq[i] + " veces");
            
        }
    
     }
}





