import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) throws Exception {
        String json = "{\"data\": {\"id\": 2, \"email\": \"a@b.com\"}, \"support\": {\"url\": \"https://...\", \"text\": \"To keep...\"}}";

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(json);

        int id = root.get("data").get("id").asInt();
        String email = root.get("data").get("email").asText();
        String url = root.get("support").get("url").asText();

        System.out.println("data.id = " + id);
        System.out.println("data.email = " + email);
        System.out.println("support.url = " + url);
    }
}