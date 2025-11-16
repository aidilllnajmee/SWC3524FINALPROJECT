// File: Patient.java
public class Patient {
    String name;
    int priority; // The original, human-readable priority (1 is highest)

    public Patient(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    
    public String toString() {
        String priorityDesc = "Unknown";
        switch (this.priority) {
            case 1: priorityDesc = "Immediate"; break;
            case 2: priorityDesc = "Delayed"; break;
            case 3: priorityDesc = "Minor"; break;
            case 4: priorityDesc = "Expectant"; break;
        }
        return String.format("Patient: %s (Priority: %d - %s)", name, priority, priorityDesc);
    }
}