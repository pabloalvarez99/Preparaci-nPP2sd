package PropertyBoss;

public class UsoComercial extends Propiedad {

	private String TipoPatente;
	
	public UsoComercial(String calle, int numero, String comuna, int avaluo, String tipoPatente) {
		super(calle, numero, comuna, avaluo);
		TipoPatente = tipoPatente;
	}
	
	public String getTipoPatente() {
		return TipoPatente;
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
