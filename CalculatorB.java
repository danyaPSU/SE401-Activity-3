public class CalculatorB {
    public int multiply(int a, int b) {
        int result = a * b;
        return result;
    }

    public static void main(String[] args) {
        CalculatorB c = new CalculatorB();
        System.out.println("Multiply: " + c.multiply(5, 6));
    }
}
