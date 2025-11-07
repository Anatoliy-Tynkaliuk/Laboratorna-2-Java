package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;

public record Message(User sender, User receiver, String content, LocalDateTime sentDate) {
    public Message {
        Utils.validateString(content, "Message content");
    }

    public static Message create(User sender, User receiver, String content) {
        return new Message(sender, receiver, content, LocalDateTime.now());
    }
}
