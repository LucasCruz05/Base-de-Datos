/*
 * 24/10/26
 * Lucas Cruz
 * Este programa, calcula el valor de A elevado a B (A^B) sin hacer uso del operador de 
 * potencia (^), siendo A y B valores introducidos por teclado, y luego muestre 
 * el resultado por pantalla.
 */
package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int valorA; //Declaración del valor A
		System.out.println("Dame un valor A: ");
		valorA = teclado.nextInt(); //Input del usuario
		
		int valorB; //Declaración del valor B
		System.out.println("Dame un valor B: ");
		valorB = teclado.nextInt(); //Input del usuario
		
		System.out.println(Math.pow(valorA, valorB)); //Uso de "Math.pow" para calcular la potencia de A elevado a B
	}

}