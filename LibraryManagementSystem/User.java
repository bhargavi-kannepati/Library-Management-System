public class User {
    private String name;
    private String userId;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }

    public String toString() {
        return userId + " - " + name;
    }
}