
public class Main {
    public static void main(String[] args) {
        PriorityScheduler scheduler = new PriorityScheduler();

        scheduler.addEmergency(new EmergencyReport("Food assistance", 50));
        scheduler.addEmergency(new EmergencyReport("Injured resident", 90));
        scheduler.addEmergency(new EmergencyReport("Person trapped in flood", 100));

        System.out.println("SAGIPCONNECT EMERGENCY PRIORITY SCHEDULER");
        while (scheduler.hasEmergencies()) {
            EmergencyReport report = scheduler.getNextEmergency();
            System.out.println(
                    report.getDescription() + " - Priority: " + report.getPriority());
        }
    }
}