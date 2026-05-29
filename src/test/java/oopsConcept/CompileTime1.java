package oopsConcept;

public class CompileTime1 {
	
	
 public void sound(String a, int b) {
	 System.out.println("Cat meow");
 }
 public void sound (double a, float g) {
	 System.out.println("Dog Sound");
 }
	public static void main(String[] args) {
		CompileTime1 p= new CompileTime1();
		p.sound(1.1, 9.9f);
		p.sound("sheet1", 10);
	}

}
