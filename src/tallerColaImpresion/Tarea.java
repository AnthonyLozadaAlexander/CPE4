package tallerColaImpresion;

import java.util.Random;

public class Tarea {
	private int marcaTiempo;
	private int paginas;
	
	public Tarea(int tiempo) {
		this.marcaTiempo = tiempo;
		Random rand = new Random();
		this.paginas = rand.nextInt(20) + 1; // desde 1 hasta 20 paginas
	}
	
	public int obtenerMarca() {
		return this.marcaTiempo;
	}
	
	public int obtenerPaginas() {
		return this.paginas; // desde 1 hasta 20 paginas devuelve
	}
	
	public int tiempoEspera(int tiempoActual) {
		// restar MarcaTiempo al tiempoActual para obtener el tiempo de espera
		int tiempoEspera = tiempoActual - this.marcaTiempo;
		return tiempoEspera;
	}

}
