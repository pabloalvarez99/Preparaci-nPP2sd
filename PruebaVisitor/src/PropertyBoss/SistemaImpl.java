package PropertyBoss;

import java.util.ArrayList;

public class SistemaImpl implements Sistema {

	private ArrayList<Propiedad> propiedades;
	
	public SistemaImpl() {
		propiedades = new ArrayList<Propiedad>();
	}


	@Override
	public void AgregarBienRaiz(String tipo, String calle, int numero, String comuna, 
			int avaluo, String[] atributosExtra) {
		
		Propiedad p = PropFactory.getPropiedad(tipo, calle, numero, comuna, avaluo, atributosExtra);
		propiedades.add(p);
		
	}


	@Override
	public String CalcularMesSinAdmin() {
		Visitor v = new VisitorCálculo(false);
		
		for (int i = 0; i < propiedades.size(); i++) {
			propiedades.get(i).accept(v);
		}
		
		String message = v.ShowInfo();
		return message;
	}


	@Override
	public String CalcularMesConAdmin() {
		Visitor v = new VisitorCálculo(true);
		
		for (int i = 0; i < propiedades.size(); i++) {
			propiedades.get(i).accept(v);
		}
		
		String message = v.ShowInfo();
		return message;
	}



}
