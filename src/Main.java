import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    public static String buildRequestBody(String name, String job) throws Exception {
        CreateUserRequest request = new CreateUserRequest(name, job);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(request);
    }

    public static void main(String[] args) throws Exception {
        String json = buildRequestBody("Anna", "QA Engineer");
        System.out.println(json);
    }
}