package Prueba;

public class Brachiosaurus extends Dinosaurio {

	private double largoCuello;

	public Brachiosaurus(String id, int peso, double altura, int velocidad, String region, double largoCuello) {
		super(id, peso, altura, velocidad, region);
		this.largoCuello = largoCuello;
	}

	@Override
	public void aceptar(VisitorDino visitor) {
		visitor.visit(this);		
	}

	public double getLargoCuello() {
		return largoCuello;
	}


	
}
