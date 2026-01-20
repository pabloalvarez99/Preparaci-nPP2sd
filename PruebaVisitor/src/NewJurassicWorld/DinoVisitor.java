package NewJurassicWorld;

public interface DinoVisitor {
	
	void visit(Tiranosaurio d);
	void visit(Triceratops d);
	void visit(Velociraptor d);
	void visit(Brachiosaurus d);
	String ShowInfo();
	
}
