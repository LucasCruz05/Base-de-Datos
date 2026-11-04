/*
 * 22/10/26
 * Lucas Cruz
 * Este programa lee 100 números no nulos y luego muestra un mensaje indicando cuántos son positivos y cuantos negativos.
 */
package ejercicio07;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int contador; //Declaración
		contador = 0;
		
		int contadorNegativo;
		contadorNegativo = 0;

		
		for(int i = 1; i<=100; i++) { //Bucle for, para pedir 100 números
			int numero;
			System.out.println("Dame un número no nulo: ");
			numero = teclado.nextInt();
			
			if (numero>0) {
			contador++; //Contador de numeros positivos
			}
			else {
				contadorNegativo++; //Contador de numeros negativos
			}
		}
			System.out.println("He leido " + contador + " números positivos");
			System.out.println("He leido " + contadorNegativo + " números negativos");
	}

}