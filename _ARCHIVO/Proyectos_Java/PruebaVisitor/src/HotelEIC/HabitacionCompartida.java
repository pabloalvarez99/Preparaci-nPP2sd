package HotelEIC;

public class HabitacionCompartida extends Habitacion {

	public HabitacionCompartida(int max) {
		super(max);
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
	
}
