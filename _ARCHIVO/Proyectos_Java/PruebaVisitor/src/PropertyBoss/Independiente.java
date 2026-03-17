package PropertyBoss;

public class Independiente extends Propiedad {

	private int costoAseoMunicipal;
	
	public Independiente(String calle, int numero, String comuna, int avaluo, int costoAseoMunicipal) {
		super(calle, numero, comuna, avaluo);
		this.costoAseoMunicipal = costoAseoMunicipal;
	}

	public int getCostoAseoMunicipal() {
		return costoAseoMunicipal;
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
