package shakhzod.exceptions;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ExceptionsDemo {
    public static void show() {
        var account = new Account();
        try {
            account.withdraw(10);
        } catch (AccountException e) {
            var cause = e.getCause();
            System.out.println(cause.getMessage());
        }

//        // 'try' with resources
//        try (
//            var reader = new FileReader("file.txt");
//            var writer = new FileWriter("...");
//        ) {
//            var value = reader.read();
//        }
//        catch (IOException e) {
//            System.out.println("Could not read data");
//        }
    }

}
