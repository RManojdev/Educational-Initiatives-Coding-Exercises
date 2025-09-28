class Logger {
    // The single instance of the class
    private static Logger instance;

    // A private constructor to prevent direct instantiation
    private Logger() {
        // Initialization code here
        System.out.println("Logger instance created.");
    }

    // Public static method to get the single instance
    public static Logger getInstance() {
        // Lazy initialization: create the instance only if it doesn't exist
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void logMessage(String message) {
        System.out.println("LOG: " + message);
    }
}

// Main class to demonstrate the pattern
public class SingletonPattern {
    public static void main(String[] args) {
        // Get the single instance of the Logger
        Logger logger1 = Logger.getInstance();
        logger1.logMessage("Application started.");

        // Try to get another instance (it will return the same one)
        Logger logger2 = Logger.getInstance();
        logger2.logMessage("Processing user data.");

        // Check if both references point to the same object
        if (logger1 == logger2) {
            System.out.println("Both logger1 and logger2 are the same instance.");
        }
    }
}