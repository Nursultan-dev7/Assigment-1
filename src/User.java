public class User extends Person {
    private int userId;

    public User(String name, int userId) {
        super(name);
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    @Override
    public void displayInfo() {
        System.out.println("User: " + name + ", ID: " + userId);
    }
}