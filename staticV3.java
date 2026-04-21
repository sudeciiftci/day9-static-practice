class App {
    static String appName;
    static int version;

    static {
        System.out.println("App is loading...");
        appName = "MyApplication";
        version = 1;
    }

    public App() {
        System.out.println("App instance created");
    }
}

public class staticV3 {
    public static void main(String[] args) {

        App a1 = new App();
        App a2 = new App();

        System.out.println(App.appName + " v" + App.version);
    }
}