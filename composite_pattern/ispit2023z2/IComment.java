package ispit2023z2;

public interface IComment {
    String getUsername();
    String getCommentId();
    String content();

    void addReply(String username, String commentId, String content, String replyToId);

    String toString(int indent);

    void like(String commentId);

    int getLikes();
}
