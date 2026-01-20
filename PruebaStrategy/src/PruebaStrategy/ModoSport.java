package PruebaStrategy;

public class ModoSport implements Strategy {

	private static ModoSport modoSport;
	private ModoSport() {}
	
	public static Strategy getModoSport() {
		if (modoSport == null) {
			modoSport = new ModoSport();
		} 
		return modoSport;
	}

	@Override
	public double calcularConsumo(int eficiencia, int distancia) {
		double newEficiencia = eficiencia * 1.25;
		return distancia / newEficiencia;
	}
}
