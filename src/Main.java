import ua.model.*;
import ua.util.Utils;

public class Main {
    public static void main(String[] args) {
        User u1 = User.create("Anatoliy", "anatoliy@mail.com");
        User u2 = User.create("Stas", "stas@mail.com");
        System.out.println("Users:");
        System.out.println(u1);
        System.out.println(u2);

        Post p1 = Post.create(u1, "My first text post", PostType.TEXT);
        Post p2 = Post.create(u2, "Look at this photo!", PostType.IMAGE);
        Post p3 = Post.create(u2, "Watch my video", PostType.VIDEO);
        System.out.println("\nPosts:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\nDescriptions of post types:");
        for (PostType type : PostType.values()) {
            System.out.println(type + " → " + Utils.describePostType(type));
        }

        System.out.println("\nExample switch-case:");
        FriendRequest fr = FriendRequest.create(u1, u2);
        FriendRequest.Status status = fr.status();

        switch (status) {
            case PENDING -> System.out.println("Friend request pending...");
            case ACCEPTED -> System.out.println("You are friends!");
            case DECLINED -> System.out.println("Request declined.");
        }

        Comment c1 = Comment.create(u2, "Nice post!");
        Message m1 = Message.create(u1, u2, "Hi Stas!");
        System.out.println("\nComment and Message:");
        System.out.println(c1);
        System.out.println(m1);
    }
}
