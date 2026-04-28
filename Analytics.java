import java.util.*;
class Analytics {
    int total;
    int completed;
    int pending;
    int missed;
    double completionRate;
    String generatedTime;
    String owner;

    void generate(List<Reminder> reminders) {
        total = reminders.size();
        completed = 0;
        for (Reminder r : reminders) {
            if (r.status.equals("COMPLETED")) completed++;
        }
        pending = total - completed;
        missed = pending; // simple simulation
        completionRate = total == 0 ? 0 : (completed * 100.0 / total);
        generatedTime = DateTimeUtil.now();
        owner = "User";

        System.out.println("\n--------------------- REMINDER ANALYTICS ---------------------");
        System.out.println("Total Reminders Created     : " + total);
        System.out.println("Completed Reminders         : " + completed);
        System.out.println("Pending Reminders           : " + pending);
        System.out.println("Missed Reminders            : " + missed);
        System.out.println("Completion Rate             : " + completionRate + "%");
        System.out.println("----------------------------------------------------------------");
    }
}

