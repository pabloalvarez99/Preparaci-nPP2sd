package NewJurassicWorld;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {

	private static Sistema sistema = new SistemaImpl();
	
	public static void main(String[] args) {
		try {
			LeerDinosaurios();
		} catch (FileNotFoundException e) {
			/*
			1) Por hemisferio, cantidad de dinosaurios por cada especie. 
			2) Dinosaurio más pesado, más alto y más veloz (no necesariamente es el mismo). 
			3) Dinosaurio con mayor tasa de adaptación: Esto se calcula de manera diferente según la especie, pero 
			siempre será el que tenga un valor más alto. 
			 */
		}
		MostrarCantXEspecie();
		
		MostrarMasPesadoMasAltoMasVeloz();
		
		MostrarDinoMayorTasa();
		
	}

	public static void MostrarCantXEspecie() {
		System.out.println(sistema.CantidadPorEspecie());
	}

	public static void MostrarMasPesadoMasAltoMasVeloz() {
		System.out.println(sistema.MasAtributo());
	}

	public static void MostrarDinoMayorTasa() {
		System.out.println(sistema.MayorTasa());
	}

	public static void LeerDinosaurios() throws FileNotFoundException {
		File arch = new File("P1Txt/fauna.txt");
		Scanner lector = new Scanner(arch);
		
		while (lector.hasNextLine()) {
			
			String line = lector.nextLine();
			String[] parts = line.split(",");
			
			String id = parts[0];
			
			String especie = parts[1];
			
			int peso = Integer.valueOf(parts[2]);
			double altura = Double.valueOf(parts[3]);
			int velocidad = Integer.valueOf(parts[4]);
			String region = parts[5];
			
			String atributo = parts[6];
			
			sistema.AgregarDinosaurio(especie, id, peso, altura, velocidad, region, atributo);
			
		}
		
		lector.close();
	}
}
