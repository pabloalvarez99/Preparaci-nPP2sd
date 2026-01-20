package Prueba;

public class TasaAdaptación implements VisitorDino {

	private Dinosaurio mejorAdaptado;
	private double maxTasaAdaptacion;
		
	@Override
	public void visit(Tiranosaurio d) {
		
		double tasaAdaptación = Math.pow(d.getPeso() * d.getAltura(), d.getCicatrices());
		if (tasaAdaptación > maxTasaAdaptacion) {
			maxTasaAdaptacion = tasaAdaptación;
			mejorAdaptado = d;
		}
		
	}

	@Override
	public void visit(Triceratops d) {
		
		double tasaAdaptación;
		
		switch (d.getPlantaFav()) {
		case "Helecho":
			tasaAdaptación = ((d.getPeso() * d.getVelocidad()) / 2);
			break;
			
		case "Cicadáceas":
			tasaAdaptación = ((d.getPeso() * d.getVelocidad()) / 3);
			break;
			
		default:
			tasaAdaptación = 0;
		}
		
		if (tasaAdaptación > maxTasaAdaptacion) {
			maxTasaAdaptacion = tasaAdaptación;
			mejorAdaptado = d;
		}
		
	}

	@Override
	public void visit(Velociraptor d) {
		
		double tasaAdaptación = d.getDistanciaRec() / d.getVelocidad();
		if (tasaAdaptación > maxTasaAdaptacion) {
			maxTasaAdaptacion = tasaAdaptación;
			mejorAdaptado = d;
		}
		
	}

	@Override
	public void visit(Brachiosaurus d) {
		
		double tasaAdaptación = ((d.getAltura() - d.getLargoCuello()) * d.getPeso());
		if (tasaAdaptación > maxTasaAdaptacion) {
			maxTasaAdaptacion = tasaAdaptación;
			mejorAdaptado = d;
		}
		
	}

	@Override
	public String showInfo() {
		String mensaje = "El dinosaurio mejor adaptado es: \n";
		mensaje += mejorAdaptado;
		return mensaje;
	}

	
}
