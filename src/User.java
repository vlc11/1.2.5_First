public class User {
    private int id;
    private String name;
    private String email;
    private String role;
    private int age;

    public User(int id, String name, String email, String role, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', role='" + role + "', age=" + age + "}";
    }
}
