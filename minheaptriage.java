import java.util.ArrayList;
import java.util.NoSuchElementException;

public class minheaptriage {

    /**
     * A Min-Heap data structure that stores Patient objects.
     * It prioritizes patients with the lowest priority number.
     */
    static class MinHeap {
        private ArrayList<Patient> heap;

        public MinHeap() {
            this.heap = new ArrayList<>();
        }

        /** Inserts a new patient into the heap. */
        public void addPatient(Patient patient) {
            heap.add(patient);
            siftUp(heap.size() - 1); // Restore heap property
        }

        /** Extracts the most critical patient (with the lowest priority number). */
        public Patient evacuateNextPatient() {
            if (isEmpty()) {
                throw new NoSuchElementException("No patients remaining to evacuate.");
            }
            Patient mostCriticalPatient = heap.get(0);
            Patient lastPatient = heap.remove(heap.size() - 1);
            if (!isEmpty()) {
                heap.set(0, lastPatient);
                siftDown(0); // Restore heap property
            }
            return mostCriticalPatient;
        }

        private void siftUp(int index) {
            int parentIndex = (index - 1) / 2;
            // Compare patient priorities
            while (index > 0 && heap.get(index).priority < heap.get(parentIndex).priority) {
                swap(index, parentIndex);
                index = parentIndex;
                parentIndex = (index - 1) / 2;
            }
        }

        private void siftDown(int index) {
            int leftChild, rightChild, smallerChild;
            while ((leftChild = 2 * index + 1) < heap.size()) {
                smallerChild = leftChild;
                rightChild = 2 * index + 2;
                // Compare patient priorities
                if (rightChild < heap.size() && heap.get(rightChild).priority < heap.get(leftChild).priority) {
                    smallerChild = rightChild;
                }
                if (heap.get(index).priority <= heap.get(smallerChild).priority) {
                    break;
                }
                swap(index, smallerChild);
                index = smallerChild;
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
        System.out.println("--- Medical Evacuation using a MIN-HEAP ---");
        System.out.println("This is the most direct approach, as lower numbers mean higher priority.\n");

        MinHeap evacuationQueue = new MinHeap();

        System.out.println("Patients arrive at the triage station in random order...");
        evacuationQueue.addPatient(new Patient("John S.", 3));   // Minor
        evacuationQueue.addPatient(new Patient("Maria G.", 1));  // Immediate
        evacuationQueue.addPatient(new Patient("Chen W.", 2));   // Delayed
        evacuationQueue.addPatient(new Patient("David B.", 1));  // Immediate
        evacuationQueue.addPatient(new Patient("Susan K.", 4));  // Expectant

        System.out.println("\nHelicopter has arrived. Evacuating patients in order of medical priority...");
        while (!evacuationQueue.isEmpty()) {
            Patient nextToEvacuate = evacuationQueue.evacuateNextPatient();
            System.out.println("Evacuating -> " + nextToEvacuate);
        }

        System.out.println("\nConclusion: The Min-Heap correctly and efficiently evacuates all Priority 1 patients first.");
    }
}