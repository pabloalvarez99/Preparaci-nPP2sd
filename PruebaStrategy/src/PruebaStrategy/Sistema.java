package PruebaStrategy;

public interface Sistema {

	void agregarVehiculo(String tipo, String vIN, String marca, String modelo, int eficiencia);

	void registrarConsumo(String vIN, String modo, int distancia);

	String CalcularKilometrajeYConsumo();

	String MayoresConsumidores();

}
