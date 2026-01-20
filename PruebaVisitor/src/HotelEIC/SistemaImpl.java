package HotelEIC;

import java.util.ArrayList;

public class SistemaImpl implements Sistema {

	private static SistemaImpl instancia;
	
	private ArrayList<Habitacion> habitaciones;
	private ArrayList<Pasajero> pasajeros;
	private int habitacionesAsignadas;
	private int precio;
	
	private int recaudado;
	
	private SistemaImpl() {
		habitaciones = new ArrayList<>();
        pasajeros = new ArrayList<>();
	}
	
	public static Sistema ImplementarSistema() {
        if (instancia == null) {
            instancia = new SistemaImpl();
        }
        return instancia;
    }

	@Override
	public void AgregarHabitacion(String tipo, int max) {
		Habitacion h = HabitacionFactory.getHabitacion(tipo, max);
		habitaciones.add(h);
	}

	@Override
	public void AgregarPasajero(String clase, String nombre) {
		Pasajero p = PasajeroFactory.getPasajero(clase, nombre);
		pasajeros.add(p);
		
		if (habitacionesAsignadas < habitaciones.size()) {
			
			if (habitaciones.get(habitacionesAsignadas).isDisponible()) {
				habitaciones.get(habitacionesAsignadas).agregarPasajero(p);
				recaudado += precio;
				if (clase.equals("PREMIUM")) {
					p.getHabitacion().setDisponible(false);
				}
			} else {
				habitacionesAsignadas++;
			}
			
		}
	}

	@Override
	public void DefinirPrecio(int precioHotel) {
		precio = precioHotel;
	}

	@Override
	public String MostrarHotel() {
		Visitor v = new VisitorHotel();
		
		for (int i = 0; i < habitaciones.size(); i++) {
			habitaciones.get(i).accept(v);
		}
		
		return v.ShowInfo();
	}

}
