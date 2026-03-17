package NewJurassicWorld;

import java.util.ArrayList;

public class SistemaImpl implements Sistema {

	private ArrayList<Dinosaurio> dinosaurios;
	
	public SistemaImpl() {
		dinosaurios = new ArrayList<>();
	}

	@Override
	public void AgregarDinosaurio(String especie, String id, int peso, 
	double altura, int velocidad, String region, String atributo) {
		Dinosaurio d = DinoFactory.getDinosaurio(especie, id, peso, altura, velocidad, region, atributo);
		dinosaurios.add(d);
	}

	@Override
	public String CantidadPorEspecie() {
		DinoVisitor v = new DinoVisitorCantidadPorEspecie();
		
		for (int i = 0; i < dinosaurios.size(); i++) {
			dinosaurios.get(i).accept(v);
		}
		
		String message = v.ShowInfo();
		
		return message;
	}

	@Override
	public String MasAtributo() {
		DinoVisitor v = new DinoVisitorMasAtributo();
		
		for (int i = 0; i < dinosaurios.size(); i++) {
			dinosaurios.get(i).accept(v);
		}
		
		String message = v.ShowInfo();
		
		return message;
	}

	@Override
	public String MayorTasa() {
		DinoVisitor v = new DinoVisitorMayorTasa();
		
		for (int i = 0; i < dinosaurios.size(); i++) {
			dinosaurios.get(i).accept(v);
		}
		
		String message = v.ShowInfo();
		
		return message;
	}
}
