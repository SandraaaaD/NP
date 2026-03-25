package ispit2023z2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Post {
    String username;
    String postContent;

    Map<String, IComment> mapa_comments;

    public Post(String username, String postContent) {
        this.username = username;
        this.postContent = postContent;

        this.mapa_comments=new HashMap<>();
    }

    public void addComment(String username, String commentId, String content, String replyToId){
        if (replyToId==null)
            mapa_comments.put(commentId,new Comment(username,commentId,content));
        else {
            for (String kluch:mapa_comments.keySet()){
                mapa_comments.get(kluch).addReply(username,commentId,content,replyToId);
            }
        }
    }


    public void likeComment (String commentId){
        for (String kluch:mapa_comments.keySet()){
            mapa_comments.get(kluch).like(commentId);
        }
    }


    @Override
    public String toString() {
        mapa_comments=mapa_comments.entrySet()
                .stream()
                .sorted(Comparator.<Map.Entry<String, IComment>>comparingInt(e->e.getValue().getLikes()).reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b)->a,
                        LinkedHashMap::new
                ));


        StringBuilder sb=new StringBuilder();
        sb.append("Post: "+postContent+"\n");
        sb.append("Written by: "+username+"\n");
        sb.append("Comments:"+"\n");
        for (String kluc: mapa_comments.keySet()){
            sb.append(mapa_comments.get(kluc).toString(8));
        }

        return sb.toString();
    }
}
