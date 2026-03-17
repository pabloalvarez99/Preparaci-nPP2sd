package IntensivaPrincipal;

import java.io.*;
import java.util.*;

public class App {

	private static Sistema sistema = SistemaImpl.getInstance();
	
	public static void main(String[] args) throws FileNotFoundException {
		
		LeerArchivo();
		
		Menu();
		
		
	
	}

	
	public static void Menu() {
		int ver = 0;
		Scanner lector = new Scanner(System.in);
		while (ver == 0) {
			
			System.out.println("\n"
					+ "Bienvenido al menu"
					+ "\n-----------------" + "\n"
					+ "1) Mostrar poder de las naciones\n"
					+ "2) Poder de los titanes y mas poderoso\n"
					+ "3) Salir.");
			System.out.print("Ingrese opción \n>");
			String opcion = lector.nextLine();
			
			switch (opcion) {
			
			case "1":
				CalcularPoderPorNación();
				break;
			
			case "2":
				CalcularPoderTitan();
				break;
			
			case "3":
				ver = 1;
				
			default:
				System.out.println("Error, opción no válida");
			}
		}
	}


	public static void CalcularPoderPorNación() {
		System.out.println(sistema.CalcularPoderNacion());
	}
	
	public static void CalcularPoderTitan() {
		System.out.println(sistema.CalcularPoderTitan());
	}

	public static void LeerArchivo() throws FileNotFoundException {

		File titanes = new File("titanes.txt");
		Scanner lector = new Scanner(titanes);
		
		while (lector.hasNextLine()) {
			
			String linea = lector.nextLine();
			String[] partes = linea.split(",");
			sistema.CargarDato(partes);
			
		}
		
		lector.close();
	}
	
}
