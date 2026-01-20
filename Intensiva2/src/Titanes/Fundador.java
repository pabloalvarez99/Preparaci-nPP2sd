package Titanes;

import Strategy.*;

public class Fundador extends Titan{

	private float NivelControl;

	
	public Fundador(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float nivelControl) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		NivelControl = nivelControl;
	}

	public float getNivelControl() {
		return NivelControl;
	}

	@Override
	public double usarStrategy() {
		calcularPoder = FundadorStrategy.getInstance(poderBase, NivelControl);
		return calcularPoder.getCalculo();
	}
	
}
