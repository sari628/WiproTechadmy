package wiproTechademy;

class Animal{
}

	class Dogesh extends Animal{
		
	}


public class TestInstanceof {
	public static void main(String[] args) {
		Dogesh d = new Dogesh();
		System.out.println(d instanceof Dogesh);
		System.out.println(d instanceof Animal);
	}

}
