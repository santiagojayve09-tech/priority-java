import java.util.Objects;

public class EmergencyReport {
    private final String description;
    private final int priority;

    public EmergencyReport(String description, int priority) {
        this.description = Objects.requireNonNull(description, "description");
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }
}
