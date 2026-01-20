package HotelEIC;

public interface Sistema {

	void AgregarHabitacion(String tipo, int max);

	void AgregarPasajero(String clase, String nombre);

	void DefinirPrecio(int precioHotel);

	String MostrarHotel();

}
