package shakhzod.executive_framework.executors;

import java.util.concurrent.CompletableFuture;

public class MailService {
    // synchronous method
    public void sendEmail() {
        LongTask.simulate();
        System.out.println("Email sent");
    }

    public CompletableFuture<Void> sendEmailAsync() {
        // convert/wrap synchronous 'sendEmail' inside a CompletableFuture object
        return CompletableFuture.runAsync(() -> sendEmail());
    }

    // public void main(String[] args) {
    //     sendEmail();
    // }
}
