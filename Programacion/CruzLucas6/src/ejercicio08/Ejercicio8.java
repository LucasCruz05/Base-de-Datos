/*
 * 23/10/26
 * Lucas Cruz
 * Este programa lee una secuencia de números no nulos hasta que se introduzca un 0, y luego muestra
 * si ha leído algún número negativo, cuantos positivos y cuantos negativos.
 */
package ejercicio08;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int contador; //Declaración
		contador = 0;
		
		int contadorNegativo;
		contadorNegativo = -1;
		
		int numero;
		numero = 1;

		
		while (numero != 0) { //Bucle while, para pedir N números y comprobar si son positivos o negativos, sale de el bucle con el nº 0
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