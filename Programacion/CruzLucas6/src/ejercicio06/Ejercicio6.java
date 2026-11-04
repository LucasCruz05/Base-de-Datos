/*
 * 22/10/26
 * Lucas Cruz
 * Este programa, lee 100 números no nulos y luego muestra un mensaje de si ha leído algún número negativo o no.
 */
package ejercicio06;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		boolean negativo; //Declaración
		negativo = false; //Usamos la var. "negativo" como comprobante de números negativos
		
		for(int i = 1; i<=100; i++) { //Bucle for, para pedir 100 números
			int numero;
			System.out.println("Dame un número no nulo: ");
			numero = teclado.nextInt();
			
			if (numero<0) {
			negativo = true;
			}
		}
		
		if (negativo == true) { //If/Else, para comprobar si había números negativos durante el bucle
		System.out.println("He leido algún número negativo");
		}
		
		else {
			System.out.println("No he leido ningún número negativo");
		}
	}

}