import java.util.ArrayList;
import java.util.NoSuchElementException;

public class MaxHeapTriage {

    /**
     * A Max-Heap data structure that stores Patient objects.
     * It prioritizes patients with the highest priority number.
     * To work for our scenario, we will store priorities as negative numbers.
     */
    static class MaxHeap {
        private ArrayList<Patient> heap;

        public MaxHeap() {
            this.heap = new ArrayList<>();
        }

        /** Inserts a new patient. NOTE: We assume the priority is already inverted. */
        public void addPatient(Patient patient) {
            heap.add(patient);
            siftUp(heap.size() - 1);
        }

        /** Extracts the patient with the highest priority number. */
        public Patient evacuateNextPatient() {
            if (isEmpty()) {
                throw new NoSuchElementException("No patients remaining to evacuate.");
            }
            Patient mostCriticalPatient = heap.get(0);
            Patient lastPatient = heap.remove(heap.size() - 1);
            if (!isEmpty()) {
                heap.set(0, lastPatient);
                siftDown(0);
            }
            return mostCriticalPatient;
        }

        private void siftUp(int index) {
            int parentIndex = (index - 1) / 2;
            // Compare patient priorities (now using > for Max-Heap)
            while (index > 0 && heap.get(index).priority > heap.get(parentIndex).priority) {
                swap(index, parentIndex);
                index = parentIndex;
                parentIndex = (index - 1) / 2;
            }
        }

        private void siftDown(int index) {
            int leftChild, rightChild, largerChild;
            while ((leftChild = 2 * index + 1) < heap.size()) {
                largerChild = leftChild;
                rightChild = 2 * index + 2;
                // Compare patient priorities (now using > for Max-Heap)
                if (rightChild < heap.size() && heap.get(rightChild).priority > heap.get(leftChild).priority) {
                    largerChild = rightChild;
                }
                if (heap.get(index).priority >= heap.get(largerChild).priority) {
                    break;
                }
                swap(index, largerChild);
                index = largerChild;
            }
        }

        private void swap(int i, int j) {
            Patient temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }

        public boolean isEmpty() {
            return heap.isEmpty();
        }
    }

    // --- Main Method to Demonstrate the Scenario ---
    public static void main(String[] args) {
        System.out.println("--- Medical Evacuation using a MAX-HEAP ---");
        System.out.println("To make this work, we must invert the priorities (e.g., Priority 1 becomes -1).\n");

        MaxHeap evacuationQueue = new MaxHeap();

        System.out.println("Patients arrive... Their priorities are inverted before being added to the queue.");

        // We store the original priority in the object for display, but use an inverted
        // value for the heap's logic. We'll create temporary patients for insertion.
        Patient p1 = new Patient("John S.", 3);
        Patient p2 = new Patient("Maria G.", 1);
        Patient p3 = new Patient("Chen W.", 2);
        Patient p4 = new Patient("David B.", 1);
        Patient p5 = new Patient("Susan K.", 4);

        evacuationQueue.addPatient(new Patient(p1.name, -p1.priority)); // 3 -> -3
        evacuationQueue.addPatient(new Patient(p2.name, -p2.priority)); // 1 -> -1
        evacuationQueue.addPatient(new Patient(p3.name, -p3.priority)); // 2 -> -2
        evacuationQueue.addPatient(new Patient(p4.name, -p4.priority)); // 1 -> -1
        evacuationQueue.addPatient(new Patient(p5.name, -p5.priority)); // 4 -> -4

        System.out.println("\nHelicopter has arrived. Evacuating patients using the Max-Heap...");
        while (!evacuationQueue.isEmpty()) {
            Patient evacuatedNode = evacuationQueue.evacuateNextPatient();
            // Re-invert the priority to get the original, human-readable value back
            Patient originalPatientData = new Patient(evacuatedNode.name, -evacuatedNode.priority);
            System.out.println("Evacuating -> " + originalPatientData);
        }

        System.out.println("\nConclusion: By inverting priorities, the Max-Heap can also correctly evacuate all Priority 1 patients first.");
    }
}