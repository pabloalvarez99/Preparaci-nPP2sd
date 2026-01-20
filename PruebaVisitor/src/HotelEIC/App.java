package HotelEIC;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {

	private static Sistema sistema = SistemaImpl.ImplementarSistema();
	
	public static void main(String[] args) throws FileNotFoundException {

		LeerArchivos();
		
		MostrarHotel();
	}

	public static void MostrarHotel() {
		System.out.println(sistema.MostrarHotel());
	}

	public static void LeerArchivos() throws FileNotFoundException {
		
		File arch = new File("P2Txt/config.txt");
		Scanner lector = new Scanner(arch);
		
		String line;
		String[] p;
		
		line = lector.nextLine();
		
		int cantidadHabitaciones = Integer.valueOf(line);
		
		for (int i = 0; i < cantidadHabitaciones; i++) {
			line = lector.nextLine();
			p = line.split(",");
			
			String tipo = p[0];
			int max = 1;
			
			if (p.length > 1) {
				max = Integer.valueOf(p[1]);
			}
			sistema.AgregarHabitacion(tipo, max);
		}
		
		line = lector.nextLine();
		p = line.split(",");
		
		for (int i = 0; i < p.length; i++) {
			String[] pasajero = p[i].split(":");
			
			String clase = pasajero[0];
			String nombre = pasajero[1];
			sistema.AgregarPasajero(clase, nombre);
		}
		
		line = lector.nextLine();
		int precioHotel = Integer.valueOf(line);
		sistema.DefinirPrecio(precioHotel);
		lector.close();
	}

}
