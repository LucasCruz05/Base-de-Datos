/*
 * 24/10/26
 * Lucas Cruz
 * Escribe un programa Java que lee una secuencia de notas (con valores que van de 0 a 10)
 * que termina con el valor -1 y nos dice si hubo o no alguna nota con valor 10.
 */
package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double nota; //Declaración
		nota = 0;
		
		boolean sobresaliente; //Uso de boolean para comprobar si hay sobresalientes
		sobresaliente = false;
		
		while (nota != -1) { //Uso de bucle while, para introducir una cantidad indefinida de notas
			System.out.println("Dame una nota (-1 para salir): ");
			nota = teclado.nextDouble(); //Input del usuario
			
			if (nota == 10) { //Uso de if/else para cambiar el valor boolean de sobresaliente
				sobresaliente = true;
			}
		}
		if (sobresaliente == true){ //Uso de if/else para escribir un print, según el valor de "sobresaliente"
			System.out.println("Alguna de las notas era un sobresaliente");
		}
		else {
			System.out.println("Ninguna de las notas era un sobresaliente");
		}
	}

}
