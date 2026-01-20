package PruebaStrategy;

public class Auto extends Vehiculo {

	public Auto(String VIN, String marca, String modelo, int eficiencia) {
		super(VIN, marca, modelo, eficiencia);
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
