import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ExternalUser externalUser = new ExternalUser("Tom Smith", "tomsmith@example.com");
        User user = ExternalUserAdapter.toUser(externalUser);
        user.showUserData();
    }
}
