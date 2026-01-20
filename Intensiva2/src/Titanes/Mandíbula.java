package Titanes;

public class Mandíbula extends Titan {
	private float FuerzaMordida;

	public Mandíbula(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float fuerzaMordida) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		FuerzaMordida = fuerzaMordida;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public float getFuerzaMordida() {
		return FuerzaMordida;
	}

	
}

