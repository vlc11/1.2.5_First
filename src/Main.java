import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) throws Exception {
        String json = "{\"id\": 2, \"name\": \"faye\", \"email\": {\"email\": \"faye@reqres.in\"}}";

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        User user = mapper.readValue(json, User.class);

        if (user.getId() != 2) {
            throw new AssertionError("id должен быть 2, а получен: " + user.getId());
        }
        if (!"faye".equals(user.getName())) {
            throw new AssertionError("name должен быть 'faye', а получен: " + user.getName());
        }

        System.out.println("id = " + user.getId());
        System.out.println("name = " + user.getName());
        System.out.println("email = " + user.getEmail().getEmail());
        System.out.println("Все проверки пройдены!");
    }
}