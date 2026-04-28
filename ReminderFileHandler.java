import java.io.*;
import java.time.*;
import java.util.*;

class ReminderFileHandler {

    private  String FILE_NAME = "reminders.txt";

    // Save reminders to file
    void saveReminders(List<Reminder> reminders) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Reminder r : reminders) {
                bw.write(r.reminderId + "," +
                         r.title + "," +
                         r.description + "," +
                         r.date + "," +
                         r.time + "," +
                         r.priority + "," +
                         r.status + "," +
                         r.snoozeCount + "," +
                         r.notified);
                bw.newLine();
            }

            System.out.println("Reminders saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving reminders.");
        }
    }

    // Load reminders from file
    List<Reminder> loadReminders() {
        List<Reminder> reminders = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Reminder r = new Reminder();
                r.reminderId = Integer.parseInt(data[0]);
                r.title = data[1];
                r.description = data[2];
                r.date = LocalDate.parse(data[3]);
                r.time = LocalTime.parse(data[4]);
                r.priority = data[5];
                r.status = data[6];
                r.snoozeCount = Integer.parseInt(data[7]);
                r.notified = Boolean.parseBoolean(data[8]);

                reminders.add(r);
            }

            System.out.println("Reminders loaded successfully.");

        } catch (IOException e) {
            System.out.println("No previous reminder data found.");
        }

        return reminders;
    }
}