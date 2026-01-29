package wiproTechademy;
import java.util.Scanner;
public class StudentScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			        Scanner sc = new Scanner(System.in);
		 
			        System.out.print("Enter student name: ");
			        String name = sc.nextLine();
		 
			        System.out.print("Enter marks in English: ");
			        int english = sc.nextInt();
		 
			        System.out.print("Enter marks in Maths: ");
			        int maths = sc.nextInt();
		 
			        int total = english + maths;
			        System.out.println("Total: "+total);
			        float percentage = total / 2.0f;
			        System.out.println("percentage: "+percentage);
		 
			        char grade;
			        if (percentage >= 90) {
			            grade = 'A';
			        } else if (percentage >= 75) {
			            grade = 'B';
			        } else if (percentage >= 50) {
			            grade = 'C';
			        } else {
			            grade = 'F';
			        }
			        System.out.println("grade: "+grade);
			    }
			}


