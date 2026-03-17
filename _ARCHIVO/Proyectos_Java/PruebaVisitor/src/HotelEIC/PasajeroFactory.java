package HotelEIC;

public class PasajeroFactory {
	
	private PasajeroFactory() {}

	public static Pasajero getPasajero(String clase, String nombre) {
		
		Pasajero p = null;
		
		switch (clase) {
		case "PREMIUM":
			p = new PasajeroPremium(nombre);
			return p;
			
		case "NORMAL":
			p = new PasajeroNormal(nombre);
			return p;
		}
		
		return p;
	}
}
