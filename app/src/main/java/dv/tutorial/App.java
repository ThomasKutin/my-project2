package dv.tutorial;

import java.util.logging.Logger;

public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static int add(int a, int b) { return a + b; }
    public static int subtract(int a, int b) { return a - b; }

    public static void main(String[] args) {
        logger.log(java.util.logging.Level.INFO, "2 + 3 = {0}", add(2, 3));
        logger.log(java.util.logging.Level.INFO, "5 - 3 = {0}", subtract(5, 3));
    }
}
