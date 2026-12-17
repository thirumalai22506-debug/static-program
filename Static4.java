class Config {
    static String name;
    static String version;
    static int users;

    static {
        name = "My App";
        version = "2.0";
        users = 100;
    }

    static void display() {
        System.out.println("App Name: " + name);
        System.out.println("Version: " + version);
        System.out.println("Max Users: " + users);
    }

    static void check(String v) {
        if (version.equals(v))
            System.out.println("Version Supported");
        else
            System.out.println("Version Not Supported");
    }
}

public class Static4 {
    public static void main(String[] args) {

        Config.display();

        Config.check("2.0");
        Config.check("3.0");
    }
}