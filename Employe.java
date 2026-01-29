package wiproTechademy;

class Emp {
 int id;
 String name;
 double salary;

 public Emp(int id, String name, double salary) {
     this.id = id;
     this.name = name;
     this.salary = salary;
 }

 void display() {
     System.out.println(id + " - " + name + " - " + salary);
 }
}

class Developer extends Emp {

 public Developer(int id, String name, double salary) {
     super(id, name, salary);
 }

 void display() {
     System.out.println("I'm a Developer");
     super.display();
 }
}

class Manager extends Emp {

 public Manager(int id, String name, double salary) {
     super(id, name, salary);
 }

 void display() {
     System.out.println("I'm a Manager");
     super.display();
 }
}

public class Employe {

 public static void main(String[] args) {

     Emp e1 = new Developer(100, "saritha", 25000);
     Emp e2 = new Manager(103, "akhila", 50000);

     e1.display();
     System.out.println();
     e2.display();
 }
}


