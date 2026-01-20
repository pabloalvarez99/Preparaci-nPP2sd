package PruebaStrategy;

public class Camioneta extends Vehiculo {

	public Camioneta(String VIN, String marca, String modelo, int eficiencia) {
		super(VIN, marca, modelo, eficiencia);
	}
	
	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
