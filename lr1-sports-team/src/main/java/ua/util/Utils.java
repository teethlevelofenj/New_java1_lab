
package ua.util;

public class Utils {
    public static String capitalize(String s) {
        ValidationHelper.requireNonEmpty(s, "String");
        return s.substring(0,1).toUpperCase() + s.substring(1).toLowerCase();
    }
}
