package PruebaStrategy;

public interface Visitor {

	void visit(SUV v);
	void visit(Camioneta v);
	void visit(Auto v);
	String ShowInfo();
	
}
