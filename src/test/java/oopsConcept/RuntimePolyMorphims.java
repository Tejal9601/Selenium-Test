package oopsConcept;

public class RuntimePolyMorphims {

	public static void main(String[] args) {
		RunTimeAnimal a;
		a= new RunTimeCat();
		a.sound();
		a= new RuntImeDog();
	a.sound();
	}

}
