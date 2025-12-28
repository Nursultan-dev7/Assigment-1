public class LibraryUser extends User {
    private String membershipType;

    public LibraryUser(String name, int userId, String membershipType) {
        super(name, userId);
        this.membershipType = membershipType;
    }

    @Override
    public void displayInfo() {
        System.out.println(
                "Library User: " + getName() +
                        ", ID: " + getUserId() +
                        ", Membership: " + membershipType
        );
    }
}
