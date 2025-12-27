package HospitalPatientSystem;

public class DischargeStackTest {
    public static void main(String[] args) {
        // Stack
        DischargeStack stack = new DischargeStack();

        System.out.println("=== 1. Adding 5 Discharge Records ");
        //  hasta taburcu etme LIFO ile
        stack.push(new DischargeRecord(13));
        stack.push(new DischargeRecord(14));
        stack.push(new DischargeRecord(15));
        stack.push(new DischargeRecord(16));
        stack.push(new DischargeRecord(17));

        stack.printStack();

        System.out.println("\n 2. Processing 2 Records");
        // LIFO
        stack.pop();
        stack.pop();

        System.out.println("\n 3. Remaining Stack State");
        stack.printStack();
    }
}