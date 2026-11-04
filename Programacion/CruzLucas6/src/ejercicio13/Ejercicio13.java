/*
 * 25/10/26
 * Lucas Cruz
 * En este programa de java, el usuario "piensa" un número del 1 al 100 y el ordenador
 * intenta adivinarlo. Es decir, el ordenador irá proponiendo números una y otra vez
 * hasta adivinarlo (el usuario deberá indicarle al ordenador si es mayor, menor
 * o igual al número que ha pensado).
 */
package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		//Explicación de las diferentes opciones para suma y resta de números
		System.out.println("Controles: " + "\n\r" + "MAYOR = Numero*2" + "\n\r"
				+ "MENOR = Numero/2" + "\n\r"
				+ "Mayor = Numero + 3" + "\n\r"
				+ "Menor = Numero - 3" + "\n\r"
				+ "mayor = Numero + 1" + "\n\r"
				+ "menor = Numero - 1" + "\n\r");
		
		byte numeroUsuario; //Declaración
		System.out.println("Dame un número: "); //Petición por consola
		numeroUsuario = teclado.nextByte(); //input de el usuario
		
		//Creamos un número aleatorio para el ordenador
		double numero;
		numero = Math.random()*100;
		
		double numeroOrdenador;
		numeroOrdenador = Math.round(numero);
		
		//Uso de el bucle while para dar indicaciones a el ordenador hasta que adivine el número
		while (numeroUsuario != numeroOrdenador) {
			String respuesta;
			respuesta = teclado.nextLine();
			
			if (respuesta.equals("MAYOR")) { //if/else dependiendo de lo que el usuario escriba en la consola
				numeroOrdenador = (numeroOrdenador * 2);
			}
			else {
				if (respuesta.equals("MENOR")) {
					numeroOrdenador = (numeroOrdenador / 2);	
				}
				else  {
					if (respuesta.equals("Mayor"))	{
						numeroOrdenador = numeroOrdenador + 3;
					}
						else {
							if (respuesta.equals("Menor")) {
								numeroOrdenador = numeroOrdenador - 3;
							}
							else {
								if (respuesta.equals("mayor")) {
									numeroOrdenador++;
								}
								else {
									numeroOrdenador--;
								}
							}
						}
					}
				}
			numeroOrdenador = Math.round(numeroOrdenador); //Quitamos los decimales de el número
			System.out.println("El ordenador adivina: " + numeroOrdenador); //Enseñamos por la consola la predicción de el ordenador
		}
		System.out.println("El ordenador adivinó el número!"); //Escribe si se ha encontrado el número
	}

}