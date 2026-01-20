package HotelEIC;

public class HabitacionSimple extends Habitacion {

	public HabitacionSimple() {
		super(1);
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
