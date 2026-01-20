package Titanes;

public class Acorazado extends Titan {
	
	private float DurezaArmadura;

	public Acorazado(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, float durezaArmadura) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		DurezaArmadura = durezaArmadura;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public float getDurezaArmadura() {
		return DurezaArmadura;
	}
	
	

}

