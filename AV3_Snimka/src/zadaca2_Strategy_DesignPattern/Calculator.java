package zadaca2_Strategy_DesignPattern;

public class Calculator {
    private double result;
    private Operation operation;

    public Calculator() {
        this.result = 0.0;
    }

    public String execute(char symbol, double value) throws UnknownOperatorException {
        if (symbol == '+'){
            operation = new Addition();
        } else if (symbol == '-') {
            operation = new Subtraction();
        } else if (symbol == '*') {
            operation = new Multiplication();
        } else if (symbol == '/')  {
            operation = new Division();
        } else throw new UnknownOperatorException(symbol);

        result = operation.calculation(result, value);
        return String.format("result %c %.2f = %.2f", symbol, value, result);
    }

    public double getResult() {
        return result;
    }

    public String init() {
        return String.format("result = %.2f", result);
    }

    @Override
    public String toString() {
        return String.format("updated result = %.2f", result);
    }

    //Calculator is on.
//        result = 0.0
//        +5
//result + 5.0 = 5.0
//        new result = 5.0
//        * 2.2
//result * 2.2 = 11.0
//updated result = 11.0
//        % 10
//        % is an unknown operation.
//        Reenter, your last line:
//        * 0.1
//result * 0.1 = 1.1
//updated result = 1.1
//r
//Final result = 1.1
//Again? (y/n)
//yes
//        result = 0.0
//        +10
//result + 10.0 = 10.0
//        new result = 10.0
//        /2
//result / 2.0 = 5.0
//updated result = 5.0
//r
//Final result = 5.0
//Again? (y/n)
//N
//End of Program

}
