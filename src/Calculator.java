public class Calculator {

    private double result = 0;

    public void add(int a) {
        result += a;
    }

    public void sub(int a) {
        result -= a;
    }

    public double getResult() {
        return this.result;
    }

    public void clear() {
        this.result = 0;
    }

    public void divide(int a) {
        this.result /= a;
    }
}
