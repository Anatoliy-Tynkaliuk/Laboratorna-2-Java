package ua.model;

import java.time.LocalDateTime;

public record FriendRequest(User sender, User receiver, Status status, LocalDateTime requestDate) {
    public enum Status { PENDING, ACCEPTED, DECLINED }

    public static FriendRequest create(User sender, User receiver) {
        return new FriendRequest(sender, receiver, Status.PENDING, LocalDateTime.now());
    }
}
