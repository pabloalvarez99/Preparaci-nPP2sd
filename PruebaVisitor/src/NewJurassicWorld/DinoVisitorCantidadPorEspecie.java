package NewJurassicWorld;

public class DinoVisitorCantidadPorEspecie implements DinoVisitor {

	private int cantTiranosaurioN;
	private int cantTiranosaurioS;

	private int cantTriceratopsN;
	private int cantTriceratopsS;

	private int cantVelociraptorN;
	private int cantVelociraptorS;

	private int cantBrachiosaurusN;
	private int cantBrachiosaurusS;
	
	@Override
	public void visit(Tiranosaurio d) {
		
		switch (d.getRegion()) {
		case "Norte":
			cantTiranosaurioN++;
			break;
			
		case "Sur":
			cantTiranosaurioS++;
			break;
		}
		
	}

	@Override
	public void visit(Triceratops d) {
		
		switch (d.getRegion()) {
		case "Norte":
			cantTriceratopsN++;
			break;
			
		case "Sur":
			cantTriceratopsS++;
			break;
		}
	}

	@Override
	public void visit(Velociraptor d) {
		
		switch (d.getRegion()) {
		case "Norte":
			cantVelociraptorN++;
			break;
			
		case "Sur":
			cantVelociraptorS++;
			break;
		}
		
	}

	@Override
	public void visit(Brachiosaurus d) {
		
		switch (d.getRegion()) {
		case "Norte":
			cantBrachiosaurusN++;
			break;
			
		case "Sur":
			cantBrachiosaurusS++;
			break;
		}
		
	}

	@Override
	public String ShowInfo() {
		String message = "En el Hemisferio Norte: \n";
		
		message += "- La cantidad de Brachiosaurus es: " + cantBrachiosaurusN + "\n";
		message += "- La cantidad de Tiranosaurios es: " + cantTiranosaurioN + "\n";
		message += "- La cantidad de Triceratops es: " + cantTriceratopsN + "\n";
		message += "- La cantidad de Velociraptor es: " + cantVelociraptorN + "\n";
		
		message += "\nEn el Hemisferio Sur: \n";
		
		message += "- La cantidad de Brachiosaurus es: " + cantBrachiosaurusS + "\n";
		message += "- La cantidad de Tiranosaurios es: " + cantTiranosaurioS + "\n";
		message += "- La cantidad de Triceratops es: " + cantTriceratopsS + "\n";
		message += "- La cantidad de Velociraptor es: " + cantVelociraptorS + "\n";
		return message;
	}

}
