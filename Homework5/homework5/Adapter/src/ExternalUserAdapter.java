public class ExternalUserAdapter {
    public static User toUser(ExternalUser user) {
        String fullName = user.getFullName();
        String email = user.getEmail();
        String[] nameParts =  fullName.split(" ");
        return new User(nameParts[0], nameParts[1], email);
    }
}
