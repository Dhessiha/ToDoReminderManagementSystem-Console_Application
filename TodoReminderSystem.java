import java.util.*;


public class TodoReminderSystem {

    Scanner sc = new Scanner(System.in);
    UserService userService = new UserService();
    ReminderService reminderService = new ReminderService();
    Settings settings = new Settings();
    Analytics analytics = new Analytics();
    boolean running = true;
    String version = "1.0";
    String mode = "Console";

    public static void main(String[] args) {
        new TodoReminderSystem().start();
    }

    void start() {
         
        while (running) {
            System.out.println("\n====================================================================");
            System.out.println("              TODO REMINDER & TASK MANAGEMENT SYSTEM");
            System.out.println("====================================================================");
            System.out.println("Execution Mode : " + mode);
            System.out.println("System Version : " + version);
            System.out.println("====================================================================");
            System.out.println("1. Register New User");
            System.out.println("2. Login Existing User");
            System.out.println("3. User Settings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> userService.register();
                case 2 -> {
                    if (userService.login()) dashboard();
                }
                case 3 -> settings.configure();
                case 4 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
    }

    void dashboard() {
        while (true) {
            System.out.println("\n============================== DASHBOARD =============================");
            System.out.println("1. Add Reminder");
            System.out.println("2. View Reminders");
            System.out.println("3. Snooze Reminder");
            System.out.println("4. Mark Reminder Completed");
            System.out.println("5. Missed Reminders");
            System.out.println("6. Reminder Analytics");
            System.out.println("7. Logout");
            System.out.print("Enter your choice : ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> reminderService.addReminder();
                case 2 -> reminderService.viewReminders();
                case 3 -> reminderService.snoozeReminder();
                case 4 -> reminderService.completeReminder();
                case 5 -> reminderService.missedReminders();
                case 6 -> analytics.generate(reminderService.reminders);
                case 7 -> {
                    System.out.println("Logout successful.");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}