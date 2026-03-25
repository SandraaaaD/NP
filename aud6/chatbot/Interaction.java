package chatbot;

import java.util.List;

public class Interaction {
    private String userId;
    private String sessionId;
    private String question;
    private long timestampQuestion;
    private String answer;
    private long timestampAnswer;
    private List<Attachment> attachments;

    public Interaction(String userId, String sessionId, String question, long timestampQuestion, String answer, long timestampAnswer, List<Attachment> attachments) {
        this.userId = userId;
        this.sessionId = sessionId;
        this.question = question;
        this.timestampQuestion = timestampQuestion;
        this.answer = answer;
        this.timestampAnswer = timestampAnswer;
        this.attachments = attachments;
    }

    public String getUserId() {
        return userId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getQuestion() {
        return question;
    }

    public long getTimestampQuestion() {
        return timestampQuestion;
    }

    public String getAnswer() {
        return answer;
    }

    public long getTimestampAnswer() {
        return timestampAnswer;
    }

    public List<Attachment> getAttachments() {
        return attachments;
    }

    @Override
    public String toString() {
        return "Interaction{" +
                "userId='" + userId + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", question='" + question + '\'' +
                ", timestampQuestion=" + timestampQuestion +
                ", answer='" + answer + '\'' +
                ", timestampAnswer=" + timestampAnswer +
                ", attachments=" + attachments +
                '}';
    }
}
