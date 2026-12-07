import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Integer> statusCodes = List.of(
                200, 201, 404, 500, 302, 404, 200, 403, 500);

        long successCount = statusCodes.stream()
                .filter(code -> code >= 200 && code < 300)
                .count();
        System.out.println("1. Успешных (2xx): " + successCount);

        long clientErrors = statusCodes.stream()
                .filter(code -> code >= 400 && code < 500)
                .count();
        System.out.println("2. Ошибок клиента (4xx): " + clientErrors);

        boolean hasServerError = statusCodes.stream()
                .anyMatch(code -> code >= 500 && code < 600);
        System.out.println("3. Есть 5xx? " + hasServerError);

        int mostFrequent = statusCodes.stream()
                .collect(Collectors.groupingBy(code -> code, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseThrow();
        System.out.println("4. Самый частый статус-код: " + mostFrequent);

        double successPercent = (double) successCount / statusCodes.size() * 100;
        System.out.printf("5. Процент успешных: %.2f%%%n", successPercent);
    }
}