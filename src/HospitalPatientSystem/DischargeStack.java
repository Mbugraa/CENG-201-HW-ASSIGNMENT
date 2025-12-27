package HospitalPatientSystem;

public class DischargeStack {

    private class StackNode {
        DischargeRecord recData;
        StackNode next;

        StackNode(DischargeRecord r) {
            this.recData = r;
            this.next = null;
        }
    }

    //Stack top
    private StackNode topRecord;

    //LIFO
    public void push(DischargeRecord record) {
        StackNode newLayer = new StackNode(record);

        if (topRecord == null) {
            topRecord = newLayer;
        } else {
            // LIFO
            newLayer.next = topRecord;

            // Eklenen yeni top
            topRecord = newLayer;
        }
        System.out.println("Discharge record pushed " + record.patientId);
    }

    // LIFO
    public DischargeRecord pop() {
        if (topRecord == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        DischargeRecord poppedItem = topRecord.recData;

        //LIFO
        topRecord = topRecord.next;

        System.out.println("Popped record for Patient ID: " + poppedItem.patientId);
        return poppedItem;
    }

    public DischargeRecord peek() {
        if (topRecord == null) {
            System.out.println("Stack is empty .");
            return null;
        }
        return topRecord.recData;
    }

    public void printStack() {
        if (topRecord == null) {
            System.out.println("No discharge records found.");
            return;
        }
        System.out.println("Discharge History");
        StackNode temp = topRecord;
        while (temp != null) {
            System.out.println(temp.recData);
            temp = temp.next;
        }
        System.out.println("- - - - - - - - - - - -");
    }
}
