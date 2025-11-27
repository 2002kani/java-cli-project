package main.exceptionHandling;

public class InvalidTagException extends Exception {
    public InvalidTagException(String text){
        super(text);
    }
}
