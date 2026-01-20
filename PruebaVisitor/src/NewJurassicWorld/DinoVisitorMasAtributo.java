package NewJurassicWorld;

public class DinoVisitorMasAtributo implements DinoVisitor {

	private Dinosaurio pesado;
	private int peso;
	
	private Dinosaurio rapido;
	private int velocidad;

	private Dinosaurio alto;
	private double altura;
	
	@Override
	public void visit(Tiranosaurio d) {
		
		if (d.getPeso() > peso) {
			peso = d.getPeso();
			pesado = d;
		}
		
		if (d.getVelocidad() > velocidad) {
			velocidad = d.getVelocidad();
			rapido = d;
		}
		
		if (d.getAltura() > altura) {
			altura = d.getAltura();
			alto = d;
		}
		
	}

	@Override
	public void visit(Triceratops d) {

		if (d.getPeso() > peso) {
			peso = d.getPeso();
			pesado = d;
		}
		
		if (d.getVelocidad() > velocidad) {
			velocidad = d.getVelocidad();
			rapido = d;
		}
		
		if (d.getAltura() > altura) {
			altura = d.getAltura();
			alto = d;
		}
		
	}

	@Override
	public void visit(Velociraptor d) {
		
		if (d.getPeso() > peso) {
			peso = d.getPeso();
			pesado = d;
		}
		
		if (d.getVelocidad() > velocidad) {
			velocidad = d.getVelocidad();
			rapido = d;
		}
		
		if (d.getAltura() > altura) {
			altura = d.getAltura();
			alto = d;
		}
		
	}

	@Override
	public void visit(Brachiosaurus d) {
		
		if (d.getPeso() > peso) {
			peso = d.getPeso();
			pesado = d;
		}
		
		if (d.getVelocidad() > velocidad) {
			velocidad = d.getVelocidad();
			rapido = d;
		}
		
		if (d.getAltura() > altura) {
			altura = d.getAltura();
			alto = d;
		}
		
	}

	@Override
	public String ShowInfo() {
		
		String message = "";
		message += "El dinosaurio más pesado es " + pesado.getId() + "(" + peso + " [KG])" + "\n";
		message += "El dinosaurio más alto es " + alto.getId() + "(" + altura + " [M])" + "\n";
		message += "El dinosaurio más rápido es " + rapido.getId() + "(" + velocidad + " [KM/H])" + "\n";
		
		return message;
	}

}
