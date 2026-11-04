/*
 * 22/10/26
 * Lucas Cruz
 * Este programa calcula números factoriales hasta N
 */
package ejercicio05;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int limite; //Declaración
		System.out.println("Dame un número límite: ");
		limite = teclado.nextInt(); //Input del usuario
		
		int factorial;
		factorial = 1;
		
		for (int i = 1; i<=limite; i++) {	//Bucle for para mostrar numeros factoriales hasta N
			System.out.println(factorial = factorial * i); //Calculo de el factorial
		}
	}

}