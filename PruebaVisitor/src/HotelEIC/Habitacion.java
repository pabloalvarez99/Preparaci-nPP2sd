package HotelEIC;

public abstract class Habitacion {

	private Pasajero[] pasajeros;
	private int cantPasajeros;
	private int max;
	private boolean disponible;
	
	public Habitacion(int max) {
		this.max = max;
	}

	public Pasajero getPasajeroN(int n) {
		return pasajeros[n];
	}

	public void agregarPasajero(Pasajero p) {
		pasajeros[cantPasajeros++] = p;
		p.asignarHabitacion(this);
		this.comprobar();
	}

	private void comprobar() {
		if (cantPasajeros == max) {
			disponible = false;
		}
	}

	public int getCantPasajeros() {
		return cantPasajeros;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean d) {
		disponible = d;
	}
	
	public abstract void accept(Visitor v);
	
}
