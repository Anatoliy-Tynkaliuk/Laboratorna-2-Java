package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;

public record Comment(User user, String content, LocalDateTime commentDate) {
    public Comment {
        Utils.validateString(content, "Comment content");
    }

    public static Comment create(User user, String content) {
        return new Comment(user, content, LocalDateTime.now());
    }
}
