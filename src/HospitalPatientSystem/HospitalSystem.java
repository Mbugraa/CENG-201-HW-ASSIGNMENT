package HospitalPatientSystem;

import java.util.HashMap;

public class HospitalSystem {

    //Tüm veri yapılarını toplama
    private PatientList allPatients;
    private TreatmentQueue normalQueue;
    private TreatmentQueue emergencyQueue;
    private DischargeStack dischargeStack;

    // Hızlı arama yapmak için HashMap kullanımı
    private HashMap<Integer, Patient> patientDatabase;

    public HospitalSystem() {
        this.allPatients = new PatientList();
        this.normalQueue = new TreatmentQueue();
        this.emergencyQueue = new TreatmentQueue();
        this.dischargeStack = new DischargeStack();
        this.patientDatabase = new HashMap<>();
    }

    // 1.Hasta Kaydetme
    public void registerPatient(int id, String name, int severity, int age) {
        Patient newPatient = new Patient(id, name, severity, age);

        // Liste hasta ekleme
        allPatients.addPatient(newPatient);

        // HashMape hasta ekleme (ID ile bulunması için)
        patientDatabase.put(id, newPatient);
    }

    // 2. muayene oluşturma
    public void requestTreatment(int id, boolean isUrgent) {
        // Bu id ile mevcutta bir hasta var mı kontrol et
        if (!patientDatabase.containsKey(id)) {
            System.out.println("Error:  " + id + " can not found!");

            return;
        }

        TreatmentRequest req = new TreatmentRequest(id, isUrgent);

        // Acil hastayı acil kuyruğuna alma
        if (isUrgent) {
            emergencyQueue.enqueue(req);
        } else {
            // Acil hasta değilse normal hasta kuyruğuna alma
            normalQueue.enqueue(req);
        }
    }

    // Tedavi (Priority)
    public void performTreatment() {
        TreatmentRequest activeRequest = null;

        // Önce ACİL kuyruğuna bakıp Eğer acil hasta varsa önce onu alma
        if (emergencyQueue.size() > 0) {
            System.out.println("Priority Treatment Started");
            activeRequest = emergencyQueue.dequeue();
        }
        // Acil hasta yoksa normal hasta kuyruğuna bak


        else if (normalQueue.size() > 0) {
            System.out.println("Standard Treatment Started");
            activeRequest = normalQueue.dequeue();
        }

        else {
            System.out.println("All queues are empty!");
            return;
        }

        // tedavi olunı taburcu listesine alma (stack)
        if (activeRequest != null) {
            DischargeRecord dRec = new DischargeRecord(activeRequest.patientId);
            dischargeStack.push(dRec);
        }
    }

    // manuel taburcu etme
    public void dischargeManually(int id) {
        if(patientDatabase.containsKey(id)){
            DischargeRecord dRec = new DischargeRecord(id);
            dischargeStack.push(dRec);
        }
    }

    // aciliyete göre sıralama
    public void triggerSorting() {
        allPatients.sortPatientsBySeverity();
    }

    // Sistemin son durumu
    public void showSystemStatus() {
        System.out.println("\nHOSPITAL DASHBOARD");
        allPatients.printList();

        System.out.println("\n[Waiting Lists]");
        System.out.print("Severity(prior) Queue: "); emergencyQueue.printQueue();
        System.out.print("Normal(standart) Queue: "); normalQueue.printQueue();

        System.out.println("\n[Discharge History]");
        dischargeStack.printStack();
        System.out.println("- - - - - - - - - - - -\n");
    }
}
