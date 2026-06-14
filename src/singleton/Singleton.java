package singleton;

public class Singleton {

    private static Singleton instance;

    // Private constructor prevents external object creation
    private Singleton() {
    }

    // Global access point
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}