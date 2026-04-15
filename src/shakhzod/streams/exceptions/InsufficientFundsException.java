package shakhzod.exceptions;

// Checked -> extends "Exception" class
// Unchecked (runtime) -> extends "RuntimeException" class

public class InsufficientFundsException
        extends Exception {
    // default constructor
    public InsufficientFundsException() {
        super("Insufficient funds in your account.");
    }

    // custom constructor
    public InsufficientFundsException(String message) {
        super(message);
    }
}
