package Prueba;

public class ContDino implements VisitorDino {

	private int contTiranosaurio, contTriceratops, contVelociraptor, contBrachiosaurus;

	@Override
	public void visit(Tiranosaurio d) {
		contTiranosaurio++;
	}

	@Override
	public void visit(Triceratops d) {
		contTriceratops++;
	}

	@Override
	public void visit(Velociraptor d) {
		contVelociraptor++;
	}

	@Override
	public void visit(Brachiosaurus d) {
		contBrachiosaurus++;
	}

	@Override
	public String showInfo() {
		String mensaje = "La cantidad de Tiranosaurios = ";
		mensaje += contTiranosaurio + "\n";
		
		mensaje = "La cantidad de Triceratops = ";
		mensaje += contTriceratops + "\n";
		
		mensaje = "La cantidad de Velociraptors = ";
		mensaje += contVelociraptor + "\n";
		
		mensaje = "La cantidad de Brachiosaurus = ";
		mensaje += contBrachiosaurus + "\n";
		
		return mensaje;
	}
	
	//La lectura de archivos se hace en la APP o en un singleton
	
}
