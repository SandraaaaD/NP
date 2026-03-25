package lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class ChatRoom {
    private String name;
    private TreeSet<String> users;

    public ChatRoom(String name) {
        this.name = name;
        this.users = new TreeSet<>();
    }

    public ChatRoom(String name, TreeSet<String> users) {
        this.name = name;
        this.users = users;
    }

    public String getName() {
        return name;
    }

    public TreeSet<String> getUsers() {
        return users;
    }

    public void addUser(String username){
        users.add(username);
    }

    public void removeUser(String username){
        if (users.contains(username)){
            users.remove(username);
        }
    }

    @Override
    public String toString() {

        StringBuilder sb=new StringBuilder();
        sb.append(name).append("\n");
        if (users.isEmpty())
            sb.append("EMPTY"+"\n");
        else {
            for (String user : users) {
                sb.append(user).append("\n");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public boolean hasUser(String username){
        return users.contains(username);
    }

    public int numUsers(){
        return users.size();
    }
}
