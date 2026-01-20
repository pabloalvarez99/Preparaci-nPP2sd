package Titanes;

public class Carro extends Titan {
	private float VelocidadCarrera;

	public Carro(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float velocidadCarrera) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		VelocidadCarrera = velocidadCarrera;
	}

	
	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}


	public float getVelocidadCarrera() {
		return VelocidadCarrera;
	}

	
}
