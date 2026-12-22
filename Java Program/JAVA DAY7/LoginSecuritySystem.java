class Security {
    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }
}

class User extends Security {
    String username;
    int attempts = 0;
    boolean locked = false;

    User(String username) {
        this.username = username;
    }

    void login(boolean correctPassword) {

        if (locked) {
            System.out.println(username + " Account Locked");
        } 
        else if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } 
        else {
            attempts++;

            System.out.println(username + " Wrong Password");
            System.out.println("Attempts: " + attempts);

            if (attempts == maxAttempts) {
                locked = true;
                System.out.println("Account Locked");
            }
        }
    }

    static boolean eligible(User u) {
        return !u.locked;
    }
}

public class LoginSecuritySystem {
    public static void main(String[] args) {

        User u1 = new User("Madhan");
        User u2 = new User("Arun");
        User u3 = new User("Bala");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);

        u3.login(false);

        System.out.println("\nLogin Eligibility:");

        System.out.println("Madhan: " + User.eligible(u1));
        System.out.println("Arun: " + User.eligible(u2));
        System.out.println("Bala: " + User.eligible(u3));
    }
}