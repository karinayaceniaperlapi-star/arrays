package ejercicioextra;

      import java.util.Random;

         public class array_tabla {

		    public static void main(String[] args) {
		    	
		        int[] tabla = new int[20];
		        cargartabla(tabla);
		        int sumaPares = sumaposicionpares(tabla);
		        long prodImpares = prodposicionimpares(tabla);
		      
		    }
		    
/*
 * Generar número entre 1 y 100
 */
		    public static int generarNumero() {
		        Random aleatorio = new Random();
		        return aleatorio.nextInt(1, 101); 
		    }
/*
 * Cargar tabla
 */
		    public static void cargartabla(int[] array) {
		        for (int i = 0; i < array.length; i++) {
		            array[i] = generarNumero();
		        }
		    }
		  
/*
 * Suma de lo números en Posición Par
 */
		    public static int sumaposicionpares(int[] tabla) {
		        int sumaPares = 0;
		        for (int i = 0; i < tabla.length; i += 2) { 
		            sumaPares = sumaPares + tabla[i];
		        }
		        return sumaPares;
		    }
		 
/*
 * Producto de los números en Posición Impar
 */

		    public static long prodposicionimpares(int[] tabla) {
		        int prodImpares = 1;
		        for (int i = 1; i < tabla.length; i += 2) { 
		            prodImpares *= tabla[i];
		        }
		        return prodImpares;
		        
		        }
		    
/*
 * Imprime tabla, suma de los números en posición par y producto de los números en posición impar
 */
		    public static void imprimirDatos(int[]tabla , int sumaPares, int prodImpares) {
		        System.out.println("Contenido de la tabla:");
		        for (int i = 0; i < tabla.length; i++) {
		            System.out.printf("Posición "+ i + ":" + tabla[i]);
		        }
		        System.out.println("Suma de los números en las posiciones pares: " + sumaPares);
		        System.out.println("Producto de los números en las posiciones impares: " + prodImpares);
		    
		}
    }
    
       
         
   

	


