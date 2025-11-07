package ua.util;

import ua.model.PostType;

public class Utils {
    public static void validateEmail(String email) {
        if (!ValidationHelper.isValidEmail(email))
            throw new IllegalArgumentException("Invalid email: " + email);
    }

    public static void validateString(String str, String fieldName) {
        if (!ValidationHelper.isNotEmpty(str))
            throw new IllegalArgumentException(fieldName + " cannot be empty");
    }

    // Приклад switch expression (Java 14+)
    public static String describePostType(PostType type) {
        return switch (type) {
            case TEXT -> "Text post — contains written content only.";
            case IMAGE -> "Image post — includes pictures.";
            case VIDEO -> "Video post — includes multimedia.";
        };
    }
}
