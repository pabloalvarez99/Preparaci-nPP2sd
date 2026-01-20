package PropertyBoss;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {

	private static Sistema sistema = new SistemaImpl();
	
	public static void main(String[] args) throws FileNotFoundException {

		LeerArchivos();
		DetMesSinAdmin();
		DetMesConAdmin();
	}

	public static void DetMesSinAdmin() {
		System.out.println(sistema.CalcularMesSinAdmin());
	}

	public static void DetMesConAdmin() {
		System.out.println(sistema.CalcularMesConAdmin());
	}

	public static void LeerArchivos() throws FileNotFoundException {

		File arch = new File("P2Txt/propiedades.txt");
		Scanner lector = new Scanner(arch);
		
		while (lector.hasNextLine()) {
			
			String line = lector.nextLine();
			String[] p = line.split("/");
			
			String tipo = p[0];
			String calle = p[1];
			int numero = Integer.valueOf(p[2]);
			String comuna = p[3];
			int avaluo = Integer.valueOf(p[4]);
			
			String[] atributosExtra = new String[2];
			atributosExtra[0] = p[5];
			
			if (p.length > 6) {
				atributosExtra[1] = p[6];
			}
				
			sistema.AgregarBienRaiz(tipo, calle, numero, comuna, avaluo, atributosExtra);
		}
		lector.close();
	}

}

