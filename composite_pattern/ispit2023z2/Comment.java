package ispit2023z2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Comment implements IComment{
    String username;
    String commentId;
    String content;

    Map<String, IComment> mapa_replays;
    int likes;

    public Comment(String username, String commentId, String content) {
        this.username = username;
        this.commentId = commentId;
        this.content = content;

        this.mapa_replays=new HashMap<>();
        this.likes=0;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getCommentId() {
        return commentId;
    }

    @Override
    public String content() {
        return content;
    }

    @Override
    public void addReply(String username, String commentId, String content, String replyToId) {
        if (replyToId.equals(getCommentId())){
            mapa_replays.put(getCommentId(),new Comment(username,commentId,content));
        }

        else {
            for (String kluch:mapa_replays.keySet()){
                mapa_replays.get(kluch).addReply(username,commentId,content,replyToId);
            }
        }
    }

    @Override
    public String toString(int indent) {
        mapa_replays=mapa_replays.entrySet()
                .stream()
                .sorted(Comparator.<Map.Entry<String, IComment>>comparingInt(e->e.getValue().getLikes()).reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b)->a,
                        LinkedHashMap::new
                ));


        StringBuilder sb=new StringBuilder();
        String space=(" ").repeat(indent);

        sb.append(space+"Comment: "+content+"\n");
        sb.append(space+"Written by: "+username+"\n");
        sb.append(space+"Likes: "+likes+"\n");


        for (String kluch: mapa_replays.keySet()){
            sb.append(mapa_replays.get(kluch).toString(indent+4));
        }

        return sb.toString();
    }

    @Override
    public void like(String commentId) {
        if (this.commentId.equals(commentId)) {
            likes+=1;
        }
        else {
            for (String kluc:mapa_replays.keySet()){
                mapa_replays.get(kluc).like(commentId);
            }
        }
    }

    @Override
    public int getLikes() {
        int vk=likes;
        for (String kluch:mapa_replays.keySet()){
            vk+=mapa_replays.get(kluch).getLikes();
        }

        return vk;
    }


}
