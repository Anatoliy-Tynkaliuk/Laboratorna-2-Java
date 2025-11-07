package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;

public record Post(User user, String content, PostType type, LocalDateTime postDate) {
    public Post {
        Utils.validateString(content, "Post content");
    }

    public static Post create(User user, String content, PostType type) {
        return new Post(user, content, type, LocalDateTime.now());
    }
}
