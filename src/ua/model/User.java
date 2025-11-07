package ua.model;

import ua.util.Utils;
import java.time.LocalDate;

public record User(String username, String email, LocalDate registrationDate) {
    public User {
        Utils.validateString(username, "Username");
        Utils.validateEmail(email);
    }

    public static User create(String username, String email) {
        return new User(username, email, LocalDate.now());
    }
}
