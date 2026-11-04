/*
 * 22/10/26
 * Lucas Cruz
 * Este programa, muestra los números pares comprendidos entre el 1 y el 200.
 * Para ello utiliza un contador y suma de 1 en 1.
 */
package ejercicio03;

public class Ejercicio3 {

	public static void main(String[] args) {
		for (int i = 1; i<=200; i++) { //Usamos un bucle for para mostrar los números pares entre 1-200
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}
	}

}