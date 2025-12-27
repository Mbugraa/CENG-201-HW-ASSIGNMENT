package HospitalPatientSystem;

public class TreatmentQueueTest {
    public static void main(String[] args) {
        TreatmentQueue hospitalQueue = new TreatmentQueue();

        System.out.println("New 8 Treatment Requests");
        //  8 hasta ekleme idli
        hospitalQueue.enqueue(new TreatmentRequest(7));
        hospitalQueue.enqueue(new TreatmentRequest(8));
        hospitalQueue.enqueue(new TreatmentRequest(9));
        hospitalQueue.enqueue(new TreatmentRequest(10));
        hospitalQueue.enqueue(new TreatmentRequest(11));
        hospitalQueue.enqueue(new TreatmentRequest(12));
        hospitalQueue.enqueue(new TreatmentRequest(13));
        hospitalQueue.enqueue(new TreatmentRequest(14));

        hospitalQueue.printQueue();

        System.out.println("\nProcessing Requests");
        hospitalQueue.dequeue();
        hospitalQueue.dequeue();
        hospitalQueue.dequeue();

        System.out.println("\nRemaining Queue");
        hospitalQueue.printQueue();

        System.out.println("Total queue: " + hospitalQueue.size());
    }
}