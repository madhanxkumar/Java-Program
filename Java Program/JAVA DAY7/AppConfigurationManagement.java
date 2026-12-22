class Configuration {
    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "My Application";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded");
    }
}

class Application extends Configuration {

    void display() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

public class AppConfigurationManagement {
    public static void main(String[] args) {

        Application a = new Application();

        a.display();

        Application.checkVersion("1.0");
        Application.checkVersion("2.0");
    }
}