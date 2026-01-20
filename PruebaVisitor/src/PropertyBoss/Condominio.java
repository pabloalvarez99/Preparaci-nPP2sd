package PropertyBoss;

public class Condominio extends Propiedad {

	private String letra;
	private int costoGastosComunes;

	public Condominio(String calle, int numero, String comuna, int avaluo, String letra, int costoGastosComunes) {
		super(calle, numero, comuna, avaluo);
		this.letra = letra;
		this.costoGastosComunes = costoGastosComunes;
	}

	public String getLetra() {
		return letra;
	}

	public int getCostoGastosComunes() {
		return costoGastosComunes;
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
