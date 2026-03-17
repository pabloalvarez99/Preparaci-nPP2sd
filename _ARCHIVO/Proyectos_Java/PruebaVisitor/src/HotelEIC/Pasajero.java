package HotelEIC;

public abstract class Pasajero {

	private Habitacion habitacion;
	private String nombre;
	
	public String getNombre() {
		return nombre;
	}

	public Pasajero(String nombre) {
		this.nombre = nombre;
	}

	public Habitacion getHabitacion() {
		return habitacion;
	}

	public void asignarHabitacion(Habitacion habitacion) {
		this.habitacion = habitacion;
	}
	
}
