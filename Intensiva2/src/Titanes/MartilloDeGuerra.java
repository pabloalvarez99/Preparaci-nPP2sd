package Titanes;

public class MartilloDeGuerra extends Titan {
	
	private String Arma;

	public MartilloDeGuerra(float peso, float altura, float poderBase, float defensa, float resistencia,
			String alianza, String arma) {
		super(peso, altura, poderBase, defensa, resistencia, alianza);
		Arma = arma;
	}

	@Override
	public float CalcularPoder() {
		// TODO Auto-generated method stub
		return 0;
	}

	public String getArma() {
		return Arma;
	}

	
	
}