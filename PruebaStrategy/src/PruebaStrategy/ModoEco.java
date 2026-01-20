package PruebaStrategy;

public class ModoEco implements Strategy {

	private static ModoEco modoEco;
	private ModoEco() {}
	
	public static Strategy getModoEco() {
		if (modoEco == null) {
			modoEco = new ModoEco();
		} 
		return modoEco;
	}

	@Override
	public double calcularConsumo(int eficiencia, int distancia) {
		double newEficiencia = eficiencia * 0.9;
		return distancia / newEficiencia;
	}

}
