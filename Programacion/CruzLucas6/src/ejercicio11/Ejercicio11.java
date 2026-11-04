/*
 * 24/10/26
 * Lucas Cruz
 * Este programa, suma independientemente los pares y los impares de los números
 * comprendidos entre 100 y 200, y luego muestra por pantalla ambas sumas
 */
package ejercicio11;

public class Ejercicio11 {

	public static void main(String[] args) {
		
		int sumaPares; //Declaración
		sumaPares = 0;
		
		int sumaImpares;
		sumaImpares = 0;
		
		for(int i = 101; i<=199; i++) { //Uso de bucle for para sumar pares e impares
			if (i % 2 == 0) { //Separamos los pares de los impares, comprobando su resto dividido entre 2
				sumaPares = (sumaPares + i);
			}
			else {
				sumaImpares = (sumaImpares + i);
			}
			
		}
		System.out.println("La suma de los números pares es: " + sumaPares); //Escribe el resultado par
		System.out.println("La suma de los números impares es: " + sumaImpares); //Escribe el resultado impar
	}

}