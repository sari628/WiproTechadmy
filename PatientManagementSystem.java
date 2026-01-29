package wiproTechademy;
import java.util.LinkedList;
public class PatientManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		
		LinkedList<String>patients=new LinkedList();
		patients.add("Sai");
		patients.add(" Krishna");
		patients.add(" Deva");
		patients.add("Akhila");
		patients.add("sresta");
		patients.add("sony");
		 
		patients.addFirst("Emergency-Ram");
		 
		patients.addLast("Pooja");
		 
		System.out.println("Patient List:" + patients);
		 
		 
		System.out.println("First Patient :" + patients.getFirst());
		 
		 
		System.out.println("Last Patient :" + patients.getLast());
		 
		System.out.println("Is Pooja present? " +patients.contains("Pooja"));
		 
		System.out.println("Postion of Deva: " +patients.indexOf("Deva"));
		  	
		System.out.println("Treated Patient: " + patients.removeFirst());
		patients.remove("Pooja");
		 
		System.out.println("Total Remaining Patients: " + patients.size());
		 
		System.out.println("Updated Patient List :");
		 
		for(String patient : patients)
		{
			System.out.println(patient);
		 
		}
		 
			
		}	 

	}


