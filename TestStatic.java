package wiproTechademy;
 
class Student {
	int rollNo;
	String name;
	static String college="IIT Delhi";
	Student(int r, String n) {
		rollNo=r;
		name=n;
	}
	void display() {
		System.out.println(rollNo + " " + name + " " + college);
	}
}
public class TestStatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(1, "saritha");
		Student s2 = new Student(2, "akhila");
		s1.display();
		s2.display();

	}

}
