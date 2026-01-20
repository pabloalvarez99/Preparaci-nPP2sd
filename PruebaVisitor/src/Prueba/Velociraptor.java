package Prueba;

public class Velociraptor extends Dinosaurio {

	private int distanciaRec;

	public Velociraptor(String id, int peso, double altura, int velocidad, String region, int distanciaRec) {
		super(id, peso, altura, velocidad, region);
		this.distanciaRec = distanciaRec;
	}

	@Override
	public void aceptar(VisitorDino visitor) {
		visitor.visit(this);		
	}

	public int getDistanciaRec() {
		return distanciaRec;
	}

	
	
}
