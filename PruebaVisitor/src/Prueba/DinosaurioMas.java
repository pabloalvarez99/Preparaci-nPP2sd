package Prueba;

public class DinosaurioMas implements VisitorDino {

	private Dinosaurio masVeloz;
	private int maxVelocidad;
	
	private Dinosaurio masAlto;
	private double maxAltura;
	
	private Dinosaurio masPesado;
	private int maxPeso;
	
	@Override
	public void visit(Tiranosaurio d) {
		if (d.getVelocidad() > maxVelocidad) {
			masVeloz = d;
			maxVelocidad = d.getVelocidad();
		}
		if (d.getAltura() > maxAltura) {
			masAlto = d;
			maxAltura = d.getAltura();
		}
		if (d.getPeso() > maxPeso) {
			masPesado = d;
			maxPeso = d.getPeso();
		}
	}

	@Override
	public void visit(Triceratops d) {
		if (d.getVelocidad() > maxVelocidad) {
			masVeloz = d;
			maxVelocidad = d.getVelocidad();
		}
		if (d.getAltura() > maxAltura) {
			masAlto = d;
			maxAltura = d.getAltura();
		}
		if (d.getPeso() > maxPeso) {
			masPesado = d;
			maxPeso = d.getPeso();
		}
	}

	@Override
	public void visit(Velociraptor d) {
		if (d.getVelocidad() > maxVelocidad) {
			masVeloz = d;
			maxVelocidad = d.getVelocidad();
		}
		if (d.getAltura() > maxAltura) {
			masAlto = d;
			maxAltura = d.getAltura();
		}
		if (d.getPeso() > maxPeso) {
			masPesado = d;
			maxPeso = d.getPeso();
		}
	}

	@Override
	public void visit(Brachiosaurus d) {
		if (d.getVelocidad() > maxVelocidad) {
			masVeloz = d;
			maxVelocidad = d.getVelocidad();
		}
		if (d.getAltura() > maxAltura) {
			masAlto = d;
			maxAltura = d.getAltura();
		}
		if (d.getPeso() > maxPeso) {
			masPesado = d;
			maxPeso = d.getPeso();
		}
	}

	@Override
	public String showInfo() {
		
		String mensaje = "El dinosaurio más veloz es: ";
		mensaje += masVeloz.toString();
		
		mensaje += "El dinosaurio más alto es: ";
		mensaje += masAlto.toString();
		
		mensaje += "El dinosaurio más pesado es: ";
		mensaje += masPesado.toString();
		
		return mensaje;
	}

}
