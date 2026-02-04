public class User {
    private String firstName;
    private String lastName;
    private String email;

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public void showUserData() {
        System.out.println("Name: " + firstName + " LastName: " + lastName + " Email: " + email);
    }
}
