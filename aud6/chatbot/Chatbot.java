package chatbot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Comparator;

public class Chatbot {
    private LLMModelDetails llmModelDetails;
    private List<String> notSupportedFiles;
    private int allowedAttachmentsSize;

    private List<Interaction> lista_interakcii;

    public Chatbot(LLMModelDetails llmModelDetails, List<String> notSupportedFiles, int allowedAttachmentsSize){
        this.llmModelDetails=llmModelDetails;
        this.notSupportedFiles=notSupportedFiles;
        this.allowedAttachmentsSize=allowedAttachmentsSize;

        this.lista_interakcii=new ArrayList<>();
    }

    public LLMModelDetails getLlmModelDetails() {
        return llmModelDetails;
    }

    public List<String> getNotSupportedFiles() {
        return notSupportedFiles;
    }

    public int getAllowedAttachmentsSize() {
        return allowedAttachmentsSize;
    }

    public void addInteraction(String userId, String sessionId, String question, long timestampQuestion, String answer, long timestampAnswer, List<Attachment> attachments) throws FileNotSupportedException, AttachmentsSizeExceededException {
        Interaction interakcija=new Interaction(userId,sessionId,question,timestampQuestion,answer,timestampAnswer,attachments);

        List<String> lista_filter=attachments.stream().map(a->a.getFileName().substring(a.getFileName().lastIndexOf('.'))).filter(nastavka->notSupportedFiles.contains(nastavka)).collect(Collectors.toList());
        if (!lista_filter.isEmpty()){
            throw new FileNotSupportedException("File extension not supported");
        }

        int vk_goleminna=attachments.stream().mapToInt(a->a.getFileSizeInMb()).sum();
        if (vk_goleminna>allowedAttachmentsSize){
            throw new AttachmentsSizeExceededException("Attachments size exceeded");
        }

        lista_interakcii.add(interakcija);
    }

    void printConversation(String userId, String sessionId){
        lista_interakcii.stream()
                .filter(i->i.getUserId().equals(userId) && i.getSessionId().equals(sessionId))
                .sorted(Comparator.comparing(Interaction::getTimestampQuestion).thenComparing(Interaction::getTimestampAnswer))
                .forEach(Interaction::toString);
    }

    void printSessionDetails(String userId, String sessionId){
        List<Interaction> int_na_korisnikot=lista_interakcii.stream()
                .filter(i->i.getUserId().equals(userId) && i.getSessionId().equals(sessionId))
                .sorted(Comparator.comparing(Interaction::getTimestampQuestion).thenComparing(Interaction::getTimestampAnswer))
                .collect(Collectors.toList());



    }











}
