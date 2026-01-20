package PruebaStrategy;

public class SUV extends Vehiculo {

	public SUV(String VIN, String marca, String modelo, int eficiencia) {
		super(VIN, marca, modelo, eficiencia);
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
