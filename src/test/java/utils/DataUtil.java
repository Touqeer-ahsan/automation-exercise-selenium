package utils;

public class DataUtil {

    // Har baar naya email, taaki "already exists" error na aaye
    public static String uniqueEmail() {
        return uniqueEmail("qa");
    }

    public static String uniqueEmail(String prefix) {
        return prefix + System.currentTimeMillis() + "@example.com";
    }
}
