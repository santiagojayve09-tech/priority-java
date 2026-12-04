import java.util.Comparator;
import java.util.Objects;

public class PriorityScheduler {
    private final MaxHeap<EmergencyReport> emergencyHeap =
            new MaxHeap<>(Comparator.comparingInt(EmergencyReport::getPriority));

    public void addEmergency(EmergencyReport report) {
        emergencyHeap.add(Objects.requireNonNull(report, "report"));
    }

    public EmergencyReport getNextEmergency() {
        return emergencyHeap.removeMax();
    }

    public EmergencyReport peekNextEmergency() {
        return emergencyHeap.peekMax();
    }

    public boolean hasEmergencies() {
        return !emergencyHeap.isEmpty();
    }

    public int getEmergencyCount() {
        return emergencyHeap.size();
    }
}
