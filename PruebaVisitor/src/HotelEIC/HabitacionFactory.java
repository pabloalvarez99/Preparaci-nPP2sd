package HotelEIC;

public class HabitacionFactory {
	
	private HabitacionFactory() {}
	
	public static Habitacion getHabitacion(String tipo, int max) {
		
		Habitacion h = null;
		
		switch (tipo) {
		
		case "S":
			h = new HabitacionSimple();
			return h;
			
		case "C":
			h = new HabitacionCompartida(max);
			return h;
		}
		
		return h;
	}

}
