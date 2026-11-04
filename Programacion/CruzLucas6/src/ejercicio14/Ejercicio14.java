/*
 * 25/10/26
 * Lucas Cruz
 * Este programa, dada una cantidad (multiplo de 5), lo convierte en billetes de la forma más optima
 */
package ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int cantidadUsuario; //Declaración
		System.out.println("Dame una cantidad (multiplo de 5) para convertir en billetes: "); //Petición
		cantidadUsuario = teclado.nextInt(); //Input del usuario
		
		//Declaración de todas las variables necesarias (tipos de billetes) que actuan como contadores
		int cantidadUsuarioTotal;
		cantidadUsuarioTotal = 0;
		
		int contadorQuinientos;
		contadorQuinientos = 0;
		
		int contadorDosCientos;
		contadorDosCientos = 0;
		
		int contadorCien;
		contadorCien = 0;
		
		int contadorCincuenta;
		contadorCincuenta = 0;
		
		int contadorVeinte;
		contadorVeinte = 0;
		
		int contadorDiez;
		contadorDiez = 0;
		
		int contadorCinco;
		contadorCinco = 0;
		
		//Uso de bucle while, que se ejecuta hasta que se convierte la cantidad introducida a billetes
		while (cantidadUsuario != 0) {
			if (cantidadUsuario  >= 500) { //Uso de if/else que actua según la cantidad introducida
				cantidadUsuario = cantidadUsuario - 500; //Paso de cantidad bruta a billete
				contadorQuinientos++; //Contador que aumenta si resta la cantidad, así, convirtiendola en billetes
			}
			else {
				if (cantidadUsuario >= 200) {
					cantidadUsuario = cantidadUsuario - 200;
					contadorDosCientos++;
				}
				else {
					if (cantidadUsuario >= 100) {
						cantidadUsuario = cantidadUsuario - 100;
						contadorCien++;
					}
					else {
						if (cantidadUsuario >= 50) {
							cantidadUsuario = cantidadUsuario - 50;
							contadorCincuenta++;
						}
						else {
							if (cantidadUsuario >= 20) {
								cantidadUsuario = cantidadUsuario - 20;
								contadorVeinte++;
							}
							else {
								if (cantidadUsuario >= 10) {
									cantidadUsuario = cantidadUsuario - 10;
									contadorDiez++;
								}
								else {
									cantidadUsuario = cantidadUsuario - 5;
									contadorCinco++;
									}
							}
						}
					}
				}
			}
		}
		teclado.close();
		
		//Lista que muestra la cantidad necesaria de billetes de cada tipo
		System.out.println("Se necesitan: " + contadorQuinientos + " billetes de 500€" );
		System.out.println("Se necesitan: " + contadorDosCientos + " billetes de 200€" );
		System.out.println("Se necesitan: " + contadorCien + " billetes de 100€" );
		System.out.println("Se necesitan: " + contadorCincuenta + " billetes de 50€" );
		System.out.println("Se necesitan: " + contadorVeinte + " billetes de 20€" );
		System.out.println("Se necesitan: " + contadorDiez + " billetes de 10€" );
		System.out.println("Se necesitan: " + contadorCinco + " billetes de 5€" );
	}

}