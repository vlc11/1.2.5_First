import java.math.BigInteger;
import java.util.stream.LongStream;

public class Main {

    public static BigInteger factorial(int value) {
        return LongStream.rangeClosed(1, value)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);
    }

    public static void main(String[] args) {
        System.out.println(factorial(1));
        System.out.println(factorial(3));
        System.out.println(factorial(5));
        System.out.println(factorial(10));
        System.out.println(factorial(20));
    }
}