package tallerPila;

import tadPila.Pila;
import tadPila.TadPila;
import tadPila.PilaVacia;

public class ExpresionPosFija {
	public static void main(String[] args) {
		Long start = System.nanoTime();
		// Creamos la expresion posfija y la separamos en elementos
		String expresion = "13 7 3 * + 5 -";
		String[] elementos = expresion.split(" ");
		// elementos = [ "13", "7", "3", "*", "+",  "5", "-" ]
		

		// Creamos la pila
		Pila<Integer> mipila = new TadPila<>("expresiones");

		try {

			// Creamos un ciclo for que recorra cada elemento del arreglo
			for (int i = 0; i < elementos.length; i++) {
				String elemento = elementos[i];

				// Preguntamos si el elemento es un operador
				if (elemento.equals("+") || elemento.equals("-") || elemento.equals("*") || elemento.equals("/")) {
					int op2 = mipila.desapilar();
					int op1 = mipila.desapilar();
					int resultado = 0;
					
					// Evaluamos el operador y realizamos la operación correspondiente
					switch (elemento) {
					case "+":
						resultado = op1 + op2;
						break;

					case "-":
						resultado = op1 - op2;
						break;

					case "*":
						resultado = op1 * op2;
						break;

					case "/":
						resultado = op1 / op2;
						break;
					}
					
					// Apilamos el resultado
					mipila.apilar(resultado);
				
					// Si el elemento no es un operador, es un número y lo apilamos
				} else {
					int numero = Integer.parseInt(elemento);
					mipila.apilar(numero);
				}
			}
			
			// Validamos si el resultado es el unico numero en la pila y mostramos el resultado
			if (mipila.numElemPila() == 1) {
				System.out.println("El resultado de la expresión es: " + mipila.cima());
				
				// Si hay mas de un numero en la pila, mostramos un mensaje de error
			} else {
				System.out.println("Error: La expresión no es válida. (Quedan numeros sin operar)");
			}
			
			// Mostramos una exepcion si la pila esta vacia
		} catch (PilaVacia e) {
			System.err.println(e.getMessage());
		}
		
		Long end = System.nanoTime();
		System.out.println("Tiempo De Ejecucion: " + (end - start) + " nanosegundos");
	}
}
