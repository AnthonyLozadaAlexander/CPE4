package tallerColaImpresion;

public class Impresora {
	private int tasaPaginas;
	private int tiempoRestante;
	private Tarea tareaActual;
	
	public Impresora(int paginas) {
		this.tasaPaginas = paginas;
		this.tareaActual = null;
		this.tiempoRestante = 0;
	}
	
	public void tictac() {
		if(this.tareaActual != null) {
			this.tiempoRestante = this.tiempoRestante - 1;
			if(this.tiempoRestante == 0) {
				this.tareaActual  = null;
			}
		}
	}
	
	public boolean estaOcupada() {
		if(this.tareaActual != null) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void iniciarNuevaTarea(Tarea nuevaTarea) {
		this.tareaActual = nuevaTarea;
		                       // (paginas obtenidas * 60 segundos) / tasa de paginas por minuto
		this.tiempoRestante = (nuevaTarea.obtenerPaginas() * 60) / this.tasaPaginas;
	}

}
