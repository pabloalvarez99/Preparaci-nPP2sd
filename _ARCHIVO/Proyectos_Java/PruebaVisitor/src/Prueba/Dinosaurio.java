package Prueba;

public abstract class Dinosaurio {

	private String id;
	private int peso;
	private double altura;
	private int velocidad;
	private String region;
	
	protected Dinosaurio(String id, int peso, double altura, int velocidad, String region) {
		this.id = id;
		this.peso = peso;
		this.altura = altura;
		this.velocidad = velocidad;
		this.region = region;
	}

	public abstract void aceptar(VisitorDino visitor);

	public String getId() {
		return id;
	}

	public int getPeso() {
		return peso;
	}

	public double getAltura() {
		return altura;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public String getRegion() {
		return region;
	}

	@Override
	public String toString() {
		return "Dinosaurio [" + id + "]";
	}
	
	
}
