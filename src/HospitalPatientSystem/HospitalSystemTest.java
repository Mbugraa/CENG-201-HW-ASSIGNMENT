package HospitalPatientSystem;

public class HospitalSystemTest {
    public static void main(String[] args) {
        //başlatma
        HospitalSystem cityHospital = new HospitalSystem();

        System.out.println("Registering 10 Patients");
        // ID, İsim, Severity (1-10), Yaş
        cityHospital.registerPatient(201, "Arif Boşluk", 3, 30);
        cityHospital.registerPatient(202, "Celil Yüksel", 9, 45);
        cityHospital.registerPatient(203, "Soner Yalçın", 2, 22);
        cityHospital.registerPatient(204, "Ali Kamer", 8, 60);
        cityHospital.registerPatient(205, "Samet Aydın", 1, 25);
        cityHospital.registerPatient(206, "Alperen Sonkaya", 7, 35);
        cityHospital.registerPatient(207, "Emre Taşdemir", 4, 28);
        cityHospital.registerPatient(208, "Mehmet Yozgatlı", 10, 70);
        cityHospital.registerPatient(209, "Deniz Ateş", 5, 40);
        cityHospital.registerPatient(210, "Can Önduygu", 6, 33);

        // Sorting Test kısmı
        System.out.println("\nPatients are prioritized according to the urgency .");
        cityHospital.triggerSorting();

        System.out.println("\nTreatment requests are creating.");
        // Acil requestlerini sistem öne alır
        cityHospital.requestTreatment(202, true);
        cityHospital.requestTreatment(204, true);
        cityHospital.requestTreatment(208, true);

        // Normal hasta requstleri
        cityHospital.requestTreatment(201, false);
        cityHospital.requestTreatment(203, false);
        cityHospital.requestTreatment(205, false);
        cityHospital.requestTreatment(207, false);
        cityHospital.requestTreatment(209, false);

        System.out.println("\nManually discharging 2(two) people.");
        // 2 kişiyi tedavi etmeden listeden çıkarma
        cityHospital.dischargeManually(206);
        cityHospital.dischargeManually(310);

        // Anlık durumu görme
        System.out.println("\nCurrent status");
        cityHospital.showSystemStatus();

        System.out.println("\n4 requests are processing.");
        //Toplam 8 istek  ama 4 kere tedavi deniyor Sistem önce 3 acil hastay normal sıradaki ilk hastayı al

        cityHospital.performTreatment();
        cityHospital.performTreatment();
        cityHospital.performTreatment();
        cityHospital.performTreatment();

        System.out.println("\nFinal System Status");
        cityHospital.showSystemStatus();
    }
}