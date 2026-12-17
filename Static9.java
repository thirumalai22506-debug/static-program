class User {
    String name;
    int attempts = 0;
    static int limit = 3;

    static {
        System.out.println("Security Policy Loaded");
    }

    User(String n) {
        name = n;
    }

    void login(boolean correct) {
        if (attempts >= limit) {
            System.out.println(name + " Account Locked");
        } else if (correct) {
            System.out.println(name + " Login Successful");
        } else {
            attempts++;
            System.out.println(name + " Wrong Password");

            if (attempts == limit)
                System.out.println(name + " Account Locked");
        }
    }
}

public class Static9 {
    public static void main(String[] args) {
        User u1 = new User("Thirumalai");
        User u2 = new User("Vineesh");
        User u3 = new User("Kumar");

        u1.login(true);

        u2.login(false);

        u3.login(false);
        u3.login(false);
        u3.login(false);
        u3.login(false);
    }
}