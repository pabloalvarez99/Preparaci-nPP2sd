package Titanes;

public class Hembra extends Titan {
	
	private float Agilidad;

	public Hembra(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float agilidad) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		Agilidad = agilidad;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public float getAgilidad() {
		return Agilidad;
	}
	
}

