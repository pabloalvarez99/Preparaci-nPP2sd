package PropertyBoss;

public class VisitorCálculo implements Visitor {

	private boolean administracion;
	
	private int condominio;
	private int usoComercial;
	private int tienda;
	private int independiente;
	private int departamento;
	
	public VisitorCálculo(boolean a) {
		administracion = a;
	}

	@Override
	public void visit(Independiente p) {
		double mensual = 0;
		if (administracion) {
			mensual = p.getAvaluo() * 5.5 / 100;
			mensual /= 12;
			mensual += p.getCostoAseoMunicipal() * 3;
		} else {
			mensual = p.getAvaluo() * 6 / 100;
			mensual /= 12;
			mensual += p.getCostoAseoMunicipal() * 3;
		}
		
		if (administracion) {
			mensual -= mensual * 0.15;
		} else {
			mensual -= mensual * 0.5;
		}
		
		independiente += mensual;
	}
	
	@Override
	public void visit(Condominio p) {
		double mensual = 0;
		if (administracion) {
			mensual = p.getAvaluo() * 4.8 / 100;
			mensual /= 12;
			mensual += p.getCostoGastosComunes();
		} else {
			mensual = p.getAvaluo() * 5 / 100;
			mensual /= 12;
			mensual += p.getCostoGastosComunes();
		}
		
		if (administracion) {
			mensual -= mensual * 0.15;
		} else {
			mensual -= mensual * 0.6;
		}
		
		condominio += mensual;
	}

	@Override
	public void visit(UsoComercial p) {
		double mensual = 0;
		mensual = p.getAvaluo() * 2 / 100;
		mensual /= 12;
		if (p.getTipoPatente().equals("Alcoholes")) {
			mensual += mensual * 0.3;
		}

		if (administracion) {
			mensual -= mensual * 0.2;
		} else {
			mensual -= mensual * 0.7;
		}
		
		usoComercial += mensual;
	}
	
	@Override
	public void visit(Departamento p) {
		double mensual = 0;
		
		mensual = p.getAvaluo() * 3.5 / 100;
		if (p.getPiso() >= 5) {
			mensual += 0.2 * mensual;
		}
		mensual /= 12;
		
		if (administracion) {
			mensual -= mensual * 0.1;
		} else {
			mensual -= mensual * 0.3;
		}
		
		departamento += mensual;
	}
	
	@Override
	public void visit(Tienda p) {
		double mensual = 0;
		mensual = p.getAvaluo() * 3 / 100;
		mensual /= 12;
		if (p.getTipoPatente().equals("Profesional") 
				|| p.getTipoPatente().equals("Comercial")) {
			mensual += 0.25 * mensual;
		}
		
		if (administracion) {
			mensual -= mensual * 0.2;
		} else {
			mensual -= mensual * 0.8;
		}
		
		tienda += mensual;
	}
	
	@Override
	public String ShowInfo() {
		String message = "";
		
		if (administracion) {
			message += "Ingresos con Administración: \n";
		} else {
			message += "Ingresos sin Administración: \n";			
		}
		
		message += "Casa Independiente: $" + independiente + "\n";
		message += "Casa en Condominio: $" + condominio + "\n";
		message += "Casa de Uso Comercial: $" + usoComercial + "\n";
		message += "Departamento: $" + departamento + "\n";
		message += "Espacio Comercial: $" + tienda + "\n";
		
		return message;
	}

}
