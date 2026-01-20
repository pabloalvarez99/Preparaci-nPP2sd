package HotelEIC;

public interface Visitor {

	public void visit(HabitacionSimple h);
	public void visit(HabitacionCompartida h);
	
	public String ShowInfo();
}
