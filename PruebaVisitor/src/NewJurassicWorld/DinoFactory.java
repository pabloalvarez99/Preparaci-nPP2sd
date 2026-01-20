package NewJurassicWorld;

public class DinoFactory {

	public static Dinosaurio getDinosaurio(String especie, String id, int peso,
			double altura, int velocidad, String region, String atributo) {
		
		Dinosaurio d;
		switch (especie) {
		
		case "Tiranosaurio":
			int cicatrices = Integer.valueOf(atributo);
			d = new Tiranosaurio(id, peso, altura, velocidad, region, cicatrices);
			return d;
			
		case "Triceratops":
			String PlantaFav = atributo;
			d = new Triceratops(id, peso, altura, velocidad, region, PlantaFav);
			return d;
			
		case "Velociraptor":
			int DistanciaRec = Integer.valueOf(atributo);
			d = new Velociraptor(id, peso, altura, velocidad, region, DistanciaRec);
			return d;
		
		case "Brachiosaurus":
			double LargoCuello = Double.valueOf(atributo);
			d = new Brachiosaurus(id, peso, altura, velocidad, region, LargoCuello);
			return d;
		
		default:
			return null;
		}
	}
}
