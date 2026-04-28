class ReminderMonitorThread extends Thread {

    private ReminderService reminderService;
    private boolean running = true;

    public ReminderMonitorThread(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    public void stopThread() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            try {
                reminderService.checkNotifications();
                Thread.sleep(10000);

            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}