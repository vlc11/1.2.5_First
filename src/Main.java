import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Integer> numbers = new LinkedList<>();

        while (scanner.hasNextInt()) {
            numbers.add(scanner.nextInt());
        }

        for (int i = numbers.size() - 1; i >= 0; i--) {
            if (i % 2 == 0) {
                numbers.remove(i);
            }
        }

        for (int i = numbers.size() - 1; i >= 0; i--) {
            System.out.print(numbers.get(i));
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}
