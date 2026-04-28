import java.util.*;

class Settings {
    Scanner sc = new Scanner(System.in);
    String theme;
    String summaryTime;
    boolean missedAlert;
    boolean analyticsEnabled;
    boolean autoDelete;
    String lastUpdated;
    String owner;
    boolean vibration;

    void configure() {
        System.out.println("\n--------------------------- USER SETTINGS ---------------------------");
        System.out.print("Select Theme (Light/Dark)              : ");
        theme = sc.nextLine();
        System.out.print("Set Daily Summary Time (HH:MM)          : ");
        summaryTime = sc.nextLine();
        System.out.print("Enable Missed Reminder Alerts (Yes/No)  : ");
        missedAlert = sc.nextLine().equalsIgnoreCase("Yes");
        System.out.print("Enable Reminder Analytics (Yes/No)      : ");
        analyticsEnabled = sc.nextLine().equalsIgnoreCase("Yes");
        System.out.print("Auto-Delete Completed Reminders (Yes/No): ");
        autoDelete = sc.nextLine().equalsIgnoreCase("Yes");

        lastUpdated = DateTimeUtil.now();
        owner = "User";

        System.out.println("\nSettings updated successfully.");
        System.out.println("--------------------------------------------------------------------");
    }
}