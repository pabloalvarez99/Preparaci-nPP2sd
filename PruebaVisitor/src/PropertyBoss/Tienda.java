package PropertyBoss;

public class Tienda extends Propiedad {

	private int numeroLocal;
	private String TipoPatente;
	
	public Tienda(String calle, int numero, String comuna, int avaluo, int numeroLocal, String tipoPatente) {
		super(calle, numero, comuna, avaluo);
		this.numeroLocal = numeroLocal;
		TipoPatente = tipoPatente;
	}

	public int getNumeroLocal() {
		return numeroLocal;
	}

	public String getTipoPatente() {
		return TipoPatente;
	}

	@Override
	public void accept(Visitor v) {
		v.visit(this);
	}
}
