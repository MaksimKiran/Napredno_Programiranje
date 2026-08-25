package zadaca2_Strategy_DesignPattern;

public class UnknownOperatorException extends Exception {
    public UnknownOperatorException(char operator) {
        super(String.format("%c is an unknown operation", operator));
    }
}
