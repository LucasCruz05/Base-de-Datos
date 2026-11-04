/*
 * 22/10/26
 * Lucas Cruz
 * Este programa, muestra los números desde el 1 hasta un número N que se introducirá por teclado.
 */
package ejercicio04;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int limite; //Declaración
		System.out.println("Dame un límite: ");
		limite = teclado.nextInt(); //Input de el usuario
		
		for (int i = 1; i<=limite; i++) { //Bucle for para mostrar los números desde el 1 hasta un número N que se introducirá por teclado.
			System.out.println(i);
		}
	}

}