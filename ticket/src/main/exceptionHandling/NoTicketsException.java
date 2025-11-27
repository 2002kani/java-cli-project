package main.exceptionHandling;

public class NoTicketsException extends Exception {
    public NoTicketsException(String text) {
        super(text);
    }
}
