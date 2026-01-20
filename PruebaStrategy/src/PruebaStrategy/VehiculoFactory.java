package PruebaStrategy;

public class VehiculoFactory {

	public static Vehiculo getVehiculo(String tipo, String VIN, String marca, 
			String modelo, int eficiencia) {
		
		Vehiculo v = null;
		
		switch (tipo) {
			
		case "S":
			v = new SUV(VIN, marca, modelo, eficiencia);
			return v;
			
		case "C":
			v = new Camioneta(VIN, marca, modelo, eficiencia);
			return v;
			
		case "P":
			v = new Auto(VIN, marca, modelo, eficiencia);
			return v;
		}
		return v;
	}
}
