package Titanes;

public class DeAtaque extends Titan {
	private float FuerzaDeCombate;

	public DeAtaque(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float fuerzaDeCombate) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		FuerzaDeCombate = fuerzaDeCombate;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public float getFuerzaDeCombate() {
		return FuerzaDeCombate;
	}

	
}

