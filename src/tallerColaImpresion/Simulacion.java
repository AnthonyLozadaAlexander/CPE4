package tallerColaImpresion;

import tadCola.Cola;
import tadCola.ColaVacia;
import tadCola.TadCola;

public class Simulacion {
	
	public static void simulacion(int numeroSegundos, int paginasPorMinuto) throws ColaVacia {
		Impresora impresoraLaboratorio = new Impresora(paginasPorMinuto);
		Cola<Integer> tiempoEspera = new TadCola<>("TiempoEspera");
		Tarea tarea, tareaSiguiente;
		int esperaPromedio, n;
		
		for (int segundoActual = 0; segundoActual < numeroSegundos; segundoActual++) {
			if(nuevaTareaImpresion()) {
				tarea = new Tarea(segundoActual);
				
				if(!impresoraLaboratorio.estaOcupada()) {
					tiempoEspera.encolar(segundoActual - tarea.tiempoEspera(segundoActual));
				}
			}
			impresoraLaboratorio.tictac();
		}
		
		n = tiempoEspera.numElemCola();
		esperaPromedio = 0;
		int save = 0;
	
		// debemos sumar todos los tiempos de espera de la cola, para esto desencolamos cada uno de los tiempos y luego los sumamos con el esperaPromedio para guardar la suma.
		while(!tiempoEspera.colaVacia()) {
			save = tiempoEspera.desencolar();
			esperaPromedio = esperaPromedio + save;
		}
		
		if(n > 0) {
		esperaPromedio = esperaPromedio / n;
		}
		
		System.out.println("Tareas Procesadas: " + n);
		System.out.println("Tiempo De Espera Promedio: " + esperaPromedio);
	}
	
	
	public static boolean nuevaTareaImpresion() {
		int numero = (int) (Math.random() * 180) + 1; // desde el 1 hasta el 180
		if(numero == 180) {
			return true;
		}else {
			return false;
		}
	}
	
	public static void main(String[] args) {
		try{
			simulacion(3600, 5);
		}catch(ColaVacia e) {}
			
		
	}

}
