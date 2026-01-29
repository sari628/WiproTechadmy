package wiproTechademy;
import java.util.*;

public class LoanEligibilitySystem {

	public static void main(String[] args) {

		        Integer age = Integer.valueOf(25);          
		        Integer cibilScore = Integer.valueOf(750);  

		      
		        ArrayList<Double> monthlyIncomeList = new ArrayList<>();
		        monthlyIncomeList.add(45000.0);
		        monthlyIncomeList.add(35000.0);
		        monthlyIncomeList.add(25000.0);

	
		        int Age = age.intValue();
		        int Cibil = cibilScore.intValue();
		        double income = monthlyIncomeList.get(0).doubleValue();

		        if (Age >= 21 && Age <= 60 &&
		            Cibil >= 650 &&
		            income >= 30000) {

		            System.out.println("Age : " + Age);
		            System.out.println("CIBIL Score : " + Cibil);
		            System.out.println("Monthly Income : " + income);
		            System.out.println("Loan Approved");

		        } else {
		            System.out.println("Age : " + Age);
		            System.out.println("CIBIL Score : " + Cibil);
		            System.out.println("Monthly Income : " + income);
		            System.out.println("Loan Rejected");
		        }
		    }
		}
	
		