package wiproTechademy;
import java.util.Map;
import java.util.TreeMap;

class Patient {
	
private int id;
private String name;
private int age;
private String disease;

 public   Patient(int id, String name, int age,String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }
   public int getId() {
     return id;
 }

 public void setName(String name) {
     this.name = name;
 }

 public void setAge(int age) {
     this.age = age;
 }

 public void setDisease(String disease) {
     this.disease = disease;
 }
    public String toString() {
    	return "Patient [ID=" + id + ", Name=" + name + ", Age=" + age + ", Disease=" + disease + "]";
    }
}


public class HospitalSystem {

   Map<Integer, Patient> patientRecords = new TreeMap<>();
     // add
    public void addPatient(Patient patient) {
        if (patientRecords.containsKey(patient.getId())) {
            System.out.println("Patient already exists with ID: " + patient.getId());
        } else {
            patientRecords.put(patient.getId(), patient);
            System.out.println("Patient added successfully.");
        }
    }

    // update
    public void updatePatient(int id, String name, int age, String disease) {
        if (patientRecords.containsKey(id)) {
            Patient patient = patientRecords.get(id);
            patient.setName(name);
            patient.setAge(age);
            patient.setDisease(disease);
            System.out.println("Patient updated successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // get ID
    public void getPatient(int id) {
        if (patientRecords.containsKey(id)) {
            System.out.println(patientRecords.get(id));
        } else {
            System.out.println("Patient not found.");
        }
    }

    // remove
    public void removePatient(int id) {
        if (patientRecords.remove(id) != null) {
            System.out.println("Patient removed successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

   // listAll
    public void listAllPatients() {
        if (patientRecords.isEmpty()) {
            System.out.println("No patients in the system.");
        } else {
        	for (Patient patient : patientRecords.values()) {
                System.out.println(patient);
            }
        }
    }

    // check
    public void checkPatientExists(int id) {
        System.out.println(patientRecords.containsKey(id)
                ? "Patient exists."
                : "Patient does not exist.");
    }

    // count
    public void countPatients() {
        System.out.println("Total patients: " + patientRecords.size());
    }

    // clear
    public void clearSystem() {
        patientRecords.clear();
        System.out.println("All patient records cleared.");
    }

    
    public static void main(String[] args) {
        HospitalSystem hospital = new HospitalSystem();

        hospital.addPatient(new Patient(103, "Raju", 30, "Fever"));
        hospital.addPatient(new Patient(101, "Anita", 25, "Cold"));
        hospital.addPatient(new Patient(102, "Krithi", 40, "Diabetes"));

        hospital.listAllPatients(); 

        hospital.getPatient(101);
        hospital.updatePatient(102, "Kiran Kumar", 41, "Diabetes");

        hospital.countPatients();
        hospital.removePatient(103);
        hospital.clearSystem();
    }
}


 