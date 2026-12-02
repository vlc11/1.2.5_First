import java.util.function.UnaryOperator;

public class Main {

    public UnaryOperator<Integer> sqrt() {
        return x -> x * x;
    }

    public static void main(String[] args) {
        Main m = new Main();
        UnaryOperator<Integer> op = m.sqrt();

        System.out.println(op.apply(5));
        System.out.println(op.apply(3));
        System.out.println(op.apply(0));
    }
}