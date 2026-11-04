/*
 * 23/10/26
 * Lucas Cruz
 * Este programa, calcula y escribe la suma y el producto de los 10 primeros números naturales.
 */
package ejercicio09;

public class Ejercicio9 {

	public static void main(String[] args) {
		
		int sumaTotal;
		sumaTotal = 0;
		
		int productoTotal;
		productoTotal = 1;
		

		for (int i = 1; i<=10; i++) {
			sumaTotal = sumaTotal + i;
			productoTotal = productoTotal * i;
		}
		System.out.println("Suma de los números: " + sumaTotal);
		System.out.println("Producto de los números: " + productoTotal);
	}

}
