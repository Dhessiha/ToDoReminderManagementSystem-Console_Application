import java.util.*;
import java.time.*;

class ReminderService {

    List<Reminder> reminders;
    Scanner sc = new Scanner(System.in);
    ReminderFileHandler fileHandler = new ReminderFileHandler();

    int counter = 1;
    int maxSnooze = 3;

    ReminderService() {
        reminders = fileHandler.loadReminders();

        
        for (Reminder r : reminders) {
            if (r.reminderId >= counter) {
                counter = r.reminderId + 1;
            }
        }
    }

    void addReminder() {
        Reminder r = new Reminder();
        r.reminderId = counter++;

        System.out.println("\n---------------- ADD REMINDER ----------------");
        System.out.print("Enter Title                : ");
        r.title = sc.nextLine();

        System.out.print("Enter Description          : ");
        r.description = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD)    : ");
        r.date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter Time (HH:MM)         : ");
        r.time = LocalTime.parse(sc.nextLine());

        System.out.print("Priority (Low/Medium/High) : ");
        r.priority = sc.nextLine();

        System.out.print("Repeat Reminder (Yes/No)   : ");
        r.repeat = sc.nextLine().equalsIgnoreCase("Yes");

        r.status = "PENDING";
        r.snoozeCount = 0;
        r.notified = false;

        reminders.add(r);
        fileHandler.saveReminders(reminders);

        System.out.println("\nReminder Created Successfully!");
        System.out.println("Reminder ID : R" + r.reminderId);
    }

    void viewReminders() {
        System.out.println("\n---------------- VIEW REMINDERS ----------------");

        updateMissedReminders();

        if (reminders.isEmpty()) {
            System.out.println("No reminders available.");
            return;
        }

        for (Reminder r : reminders) {
            System.out.println("\nReminder ID : R" + r.reminderId);
            System.out.println("Title       : " + r.title);
            System.out.println("Priority    : " + r.priority);
            System.out.println("Date & Time : " + r.date + " " + r.time);
            System.out.println("Repeat      : " + (r.repeat ? "Yes" : "No"));
            System.out.println("Status      : " + r.status);
        }
    }

    void snoozeReminder() {
        System.out.print("\nEnter Reminder ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Reminder r : reminders) {
            if (r.reminderId == id) {

                if (r.snoozeCount >= maxSnooze) {
                    System.out.println("Maximum Snooze Limit Reached!");
                    return;
                }

                r.time = r.time.plusMinutes(10);   // Adds 10 mins
                r.snoozeCount++;
                r.status = "PENDING";
                r.notified = false;

                fileHandler.saveReminders(reminders);

                System.out.println("Reminder Snoozed by 10 Minutes.");
                return;
            }
        }

        System.out.println("Reminder not found.");
    }

    void completeReminder() {
        System.out.print("\nEnter Reminder ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Reminder r : reminders) {
            if (r.reminderId == id) {
                r.status = "COMPLETED";
                fileHandler.saveReminders(reminders);

                System.out.println("Reminder Completed Successfully!");
                System.out.println("Completion Time : " + DateTimeUtil.now());
                return;
            }
        }

        System.out.println("Reminder not found.");
    }

    void updateMissedReminders() {
        LocalDateTime now = LocalDateTime.now();

        for (Reminder r : reminders) {
            LocalDateTime reminderTime = LocalDateTime.of(r.date, r.time);

            if (r.status.equals("PENDING") && now.isAfter(reminderTime)) {
                r.status = "MISSED";
            }
        }
    }

    void checkNotifications() {
        LocalDateTime now = LocalDateTime.now();

        for (Reminder r : reminders) {
            LocalDateTime reminderTime = LocalDateTime.of(r.date, r.time);

            if (r.status.equals("PENDING") && !r.notified && now.isAfter(reminderTime)) {
                System.out.println("\n*** REMINDER ALERT ***");
                System.out.println("Reminder ID : R" + r.reminderId);
                System.out.println("Title       : " + r.title);
                System.out.println("Scheduled   : " + r.date + " " + r.time);
                r.notified = true;
            }
        }
    }

    void missedReminders() {
        updateMissedReminders();

        System.out.println("\n---------------- MISSED REMINDERS ----------------");

        boolean found = false;

        for (Reminder r : reminders) {
            if (r.status.equals("MISSED")) {
                System.out.println("Reminder ID : R" + r.reminderId);
                System.out.println("Title       : " + r.title);
                System.out.println("Scheduled   : " + r.date + " " + r.time);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No missed reminders.");
        }
    }
}