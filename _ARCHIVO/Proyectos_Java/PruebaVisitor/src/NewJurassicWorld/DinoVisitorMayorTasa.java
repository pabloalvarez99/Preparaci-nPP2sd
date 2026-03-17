package NewJurassicWorld;

public class DinoVisitorMayorTasa implements DinoVisitor {

	private double mayorTasa;
	private String especie;
	private Dinosaurio masAdaptado;
	
	@Override
	public void visit(Tiranosaurio d) {
		double tasa = d.getPeso() / Math.pow(d.getAltura(), d.getCicatrices());
		
		if (tasa > mayorTasa) {
			mayorTasa = tasa;
			masAdaptado = d;
			especie = "Tiranosaurio";
		}
	}

	@Override
	public void visit(Triceratops d) {
		double tasa = 0;
		
		switch (d.getPlantaFav()) {
		
		case "Helechos":
			tasa = (d.getPeso() * d.getVelocidad()) / 2;
			break;
			
		case "Cicadáceas":
			tasa = (d.getPeso() * d.getVelocidad()) / 3;
			break;
		
		}
		
		if (tasa > mayorTasa) {
			mayorTasa = tasa;
			masAdaptado = d;
			especie = "Triceratops";
		}
	}

	@Override
	public void visit(Velociraptor d) {
		double tasa = d.getDistanciaRec() / d.getVelocidad();
		
		if (tasa > mayorTasa) {
			mayorTasa = tasa;
			masAdaptado = d;
			especie = "Velociraptor";
		}
	}

	@Override
	public void visit(Brachiosaurus d) {
		double tasa = (d.getAltura() - d.getLargoCuello()) * d.getPeso();
		
		if (tasa > mayorTasa) {
			mayorTasa = tasa;
			masAdaptado = d;
			especie = "Brachiosaurus";
		}
	}

	@Override
	public String ShowInfo() {
		String message = "El dinosaurio mejor adaptado es: (" + especie + ")" + masAdaptado.getId();
		return message;
	}

}
