import java.util.HashSet;
import java.util.Set;

public class Main {

    public static <T> Set<T> symmetricDifference(Set<? extends T> set1, Set<? extends T> set2) {
        Set<T> result = new HashSet<>(set1);

        for (T element : set2) {
            if (!set1.contains(element)) {
                result.add(element);
            } else {
                result.remove(element);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>(Set.of(1, 2, 3));
        Set<Integer> set2 = new HashSet<>(Set.of(0, 1, 2));

        Set<Integer> result = symmetricDifference(set1, set2);
        System.out.println(result);
        System.out.println(set1);
        System.out.println(set2);
    }
}