package zadaca2_Strategy_DesignPattern;

public class Multiplication implements Operation {
    @Override
    public double calculation(double num1, double num2) {
        return num1 * num2;
    }
}
