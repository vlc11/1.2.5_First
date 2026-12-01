import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static Map<String, Long> getSalesMap(Reader reader) {
        Map<String, Long> salesMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(reader)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s+");
                if (parts.length < 2) {
                    continue;
                }

                String name = parts[0];
                long amount = Long.parseLong(parts[1]);

                salesMap.merge(name, amount, Long::sum);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return salesMap;
    }

    public static void main(String[] args) {
        String data = "Алексей 3000\n" +
                "Дмитрий 9000\n" +
                "Антон 3000\n" +
                "Алексей 7000\n";

        Reader reader = new java.io.StringReader(data);
        Map<String, Long> result = getSalesMap(reader);
        System.out.println(result);
    }
}