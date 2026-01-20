package PropertyBoss;

public interface Visitor {

	public void visit(Condominio condominio);

	public void visit(UsoComercial usoComercial);

	public void visit(Tienda tienda);

	public void visit(Independiente independiente);

	public void visit(Departamento departamento);
	
	public String ShowInfo();
}
