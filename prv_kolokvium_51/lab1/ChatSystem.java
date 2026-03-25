package lab1;

import java.util.*;

public class ChatSystem {
    public Map<String, TreeSet<String>> mapa;
    public List<String> registrirani_korisnici;

    public ChatSystem() {
        this.mapa=new TreeMap<>();
        this.registrirani_korisnici=new ArrayList<>();
    }

    public void addRoom(String roomName){
        mapa.put(roomName,new TreeSet<>());
    }

    public void removeRoom(String roomName){
        mapa.remove(roomName);
    }

    public ChatRoom getRoom(String roomName) throws NoSuchRoomException{
        if (mapa.keySet().contains(roomName))
            return new ChatRoom(roomName,mapa.get(roomName));
        else
            throw new NoSuchRoomException(roomName);
    }

    public void register(String userName) {
        registrirani_korisnici.add(userName);


//        Map.Entry<String, List<String>> room =
//                mapa.entrySet()
//                        .stream()
//                        .min(
//                                Comparator
//                                        .comparing((Map.Entry<String, List<String>> e) -> e.getValue().size())   // по големина
//                                        .thenComparing(Map.Entry::getKey)                                       // по име
//                        ).orElse(null);
//        if (room!=null)
//            room.getValue().add(userName);
        String roomName =
                mapa.entrySet()
                        .stream()
                        .min(
                                Comparator
                                        .comparing((Map.Entry<String, TreeSet<String>> e) -> e.getValue().size()) // по големина
                                        .thenComparing(Map.Entry::getKey)                                       // по име
                        )
                        .map(Map.Entry::getKey)
                        .orElse(null);


        if (roomName != null) {
            mapa.get(roomName).add(userName);
        }




    }

    public void registerAndJoin(String userName, String roomName){
        registrirani_korisnici.add(userName);

        mapa.get(roomName).add(userName);
    }

    public void joinRoom(String userName, String roomName) throws NoSuchRoomException, NoSuchUserException{
        if (!registrirani_korisnici.contains(userName))
            throw new NoSuchUserException(userName);

        if (!mapa.keySet().contains(roomName))
            throw new NoSuchRoomException(roomName);

        mapa.get(roomName).add(userName);
    }

    public void leaveRoom(String userName, String roomName) throws NoSuchRoomException, NoSuchUserException{
        if (!registrirani_korisnici.contains(userName))
            throw new NoSuchUserException(userName);

        if (!mapa.keySet().contains(roomName))
            throw new NoSuchRoomException(roomName);

        mapa.get(roomName).remove(userName);
    }

    public void followFriend(String username, String friend_username) throws NoSuchUserException{
        if (!registrirani_korisnici.contains(username))
            throw new NoSuchUserException(username);

        mapa.values().stream().filter(lista->lista.contains(friend_username)).forEach(lista->lista.add(username));
    }
}
