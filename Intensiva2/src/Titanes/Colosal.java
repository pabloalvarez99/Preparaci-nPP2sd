package Titanes;


public class Colosal extends Titan{

	private float PoderDestructivo;
	private float TemperaturaCorporal;
	
	public Colosal(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float poderDestructivo, float temperaturaCorporal) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		PoderDestructivo = poderDestructivo;
		TemperaturaCorporal = temperaturaCorporal;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public float getPoderDestructivo() {
		return PoderDestructivo;
	}

	public float getTemperaturaCorporal() {
		return TemperaturaCorporal;
	}

	
}

