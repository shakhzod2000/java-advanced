package shakhzod;

import shakhzod.executive_framework.executors.MailService;

public class Main {
    public static void main(String[] args) {
        var service = new MailService();
        service.sendEmailAsync(); // non-blocking call
        System.out.println("Done");

        // wait for the task to complete
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
