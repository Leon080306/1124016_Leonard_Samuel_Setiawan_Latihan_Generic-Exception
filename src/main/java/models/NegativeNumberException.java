package models;

public class NegativeNumberException extends Exception {
    public NegativeNumberException() {
        super("Please enter a positive number");
    }
}
