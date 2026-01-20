package HotelEIC;

public class VisitorHotel implements Visitor{
	private String message;

	@Override
	public void visit(HabitacionSimple h) {
		message += "Habitacion Simple: \n";
		message += " - " + h.getPasajeroN(0).getNombre();
	}

	@Override
	public void visit(HabitacionCompartida h) {
		message += "Habitacion Compartida: (" + h.getCantPasajeros() + ")\n";
		for (int i = 0; i < h.getCantPasajeros(); i++) {
			message += " - " + h.getPasajeroN(i).getNombre();
		}
	}

	@Override
	public String ShowInfo() {
		return message;
	}
}
