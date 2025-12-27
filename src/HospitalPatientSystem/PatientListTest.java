package HospitalPatientSystem;

public class PatientListTest {
    public static void main(String[] args) {
        // Yeni liste oluşturma
        PatientList myPatientList = new PatientList();

        // hasta ekleme
        System.out.println("=== Adding 5 Patients ===");
        myPatientList.addPatient(new Patient(1261, "Tarık Kör", 9, 41));
        myPatientList.addPatient(new Patient(499, "Arif Sağ", 3, 39));
        myPatientList.addPatient(new Patient(501, "Musa Eroğlu", 1, 45));
        myPatientList.addPatient(new Patient(503, "Buğra Şahin", 4, 43));
        myPatientList.addPatient(new Patient(505, "Serhat Ay", 8, 35));

        // Listeyi görme
        myPatientList.printList();

        // hastayı silme ıd
        System.out.println("\n=== Removing patient with ID 499 ");

        myPatientList.removePatient(499);

        // Kodu test için listede olmayan birini silme
        System.out.println("\n=== Trying to remove non-existing ID 1623  ");

        myPatientList.removePatient(1623);

        // hasta arama ıd
        System.out.println("\n=== Searching for Patient with ID 501 ");
        Patient found = myPatientList.findPatient(501);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Patient is not found.");
        }

        // Listeyi yazdır
        System.out.println("\n=== Final Patient List ===");
        myPatientList.printList();
    }
}