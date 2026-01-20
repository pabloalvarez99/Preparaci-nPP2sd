package Titanes;

public class Bestia extends Titan {
	
	private float LargoBrazos;
	private float FuerzaLanzamiento;
	
	public Bestia(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float largoBrazos, float fuerzaLanzamiento) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		LargoBrazos = largoBrazos;
		FuerzaLanzamiento = fuerzaLanzamiento;
	}
	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public float getLargoBrazos() {
		return LargoBrazos;
	}
	public float getFuerzaLanzamiento() {
		return FuerzaLanzamiento;
	}
	
	
}

