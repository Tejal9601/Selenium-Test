package oopsConcept;

public class CompileTimePolymorphism {

	public void cat(String a) {
		System.out.println("cat");
		
	}
	public void cat(int c, String w, float b) {
		System.out.println("second method");
	}
	public void cat(double d, int c, String r) {
		
	}
	public static void main(String[] args) {
		CompileTimePolymorphism p = new CompileTimePolymorphism();
		p.cat(0, "cgh", 0);
	}
}
