import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<User> users = List.of(
                new User(1, "Vlad", "vlad@gmail.com", "ADMIN", 20),
                new User(2, "Oleg", "oleg@gmail.com", "USER", 30),
                new User(3, "Anna", "anna@gmail.com", "ADMIN", 40),
                new User(4, "Ivan", "ivan@gmail.com", "USER", 50),
                new User(5, "Arnold", "arnold@gmail.com", "ADMIN", 60),
                new User(6, "Olga", "olga@gmail.com", "USER", 70)
                );

        List<String> emails = users.stream()
                .filter(user -> user.getAge() > 25)
                .map(User::getEmail)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Emails (age > 25, sorted): " + emails);

        User oldtest = users.stream()
                .max(Comparator.comparingInt(User::getAge))
                .orElse(null);
        System.out.println("2. Самый максимальный: " + oldtest);

        boolean hasAdmin = users.stream()
                .anyMatch(u -> "ADMIN".equals(u.getRole()));
        System.out.println("3. Есть ADMIN? " + hasAdmin);

        Map<String, List<User>> byRole = users.stream()
                .collect(Collectors.groupingBy(User::getRole));
        System.out.println("4. По ролям: ");
        byRole.forEach((role, list) -> System.out.println("   " + role + " -> " + list.size() + " человек"));

        String names = users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
        System.out.println("5. Имена: " + names);
    }
}