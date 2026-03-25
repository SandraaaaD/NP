package z1lab;

import java.util.ArrayList;
import java.util.List;

interface IAKcii{ //se gledat od main
    void pressPlay();
    void pressStop();
    void pressFWD();
    void pressREW();

    void printCurrentSong();
}

class Song{
    String naslov;
    String izveduvach;

    public Song(String naslov, String izveduvach) {
        this.naslov = naslov;
        this.izveduvach = izveduvach;
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + naslov + '\'' +
                ", artist='" + izveduvach + '\'' +
                '}';
    }
}

abstract class State implements IAKcii{
    MP3Player mp3Player;

    public State(MP3Player mp3Player) {
        this.mp3Player = mp3Player;
    }
}


class NEPejPesnaState extends State{

    public NEPejPesnaState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println(String.format("Song %d is playing",mp3Player.momentalen_indeks));
        mp3Player.state=new PEJPesnaState(mp3Player);
    }

    @Override
    public void pressStop() {
        System.out.println("Songs are stopped");
        mp3Player.momentalen_indeks=0;
        mp3Player.momentalna_pesna=mp3Player.playlista.get(0);

    }

    @Override
    public void pressFWD() {
        System.out.println("Forward...");
        mp3Player.state=new PEJPesnaState(mp3Player);

        if (mp3Player.momentalen_indeks==mp3Player.playlista.size()-1){
            mp3Player.momentalen_indeks=0;
        }

        else {
            mp3Player.momentalen_indeks=mp3Player.momentalen_indeks+1;
        }

        mp3Player.momentalna_pesna=mp3Player.playlista.get(mp3Player.momentalen_indeks);

    }

    @Override
    public void pressREW() {
        mp3Player.state=new PEJPesnaState(mp3Player);

        if (mp3Player.momentalen_indeks==0){
            mp3Player.momentalen_indeks=mp3Player.playlista.size()-1;
        }

        else {
            mp3Player.momentalen_indeks=mp3Player.momentalen_indeks-1;
        }

        mp3Player.momentalna_pesna=mp3Player.playlista.get(mp3Player.momentalen_indeks);

    }

    @Override
    public void printCurrentSong() {
        System.out.println(mp3Player.momentalna_pesna);
    }
}

class PEJPesnaState extends State{

    public PEJPesnaState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println("Song is already playing");

    }

    @Override
    public void pressStop() {
        System.out.println(String.format("Song %d is paused",mp3Player.momentalen_indeks));
        mp3Player.state=new NEPejPesnaState(mp3Player);

    }

    @Override
    public void pressFWD() {
        mp3Player.state=new PEJPesnaState(mp3Player);

        if (mp3Player.momentalen_indeks==mp3Player.playlista.size()-1){
            mp3Player.momentalen_indeks=0;
        }

        else {
            mp3Player.momentalen_indeks=mp3Player.momentalen_indeks+1;
        }

        mp3Player.momentalna_pesna=mp3Player.playlista.get(mp3Player.momentalen_indeks);

    }

    @Override
    public void pressREW() {
        mp3Player.state=new PEJPesnaState(mp3Player);

        if (mp3Player.momentalen_indeks==0){
            mp3Player.momentalen_indeks=mp3Player.playlista.size()-1;
        }

        else {
            mp3Player.momentalen_indeks=mp3Player.momentalen_indeks-1;
        }

        mp3Player.momentalna_pesna=mp3Player.playlista.get(mp3Player.momentalen_indeks);

    }

    @Override
    public void printCurrentSong() {
        System.out.println(mp3Player.momentalna_pesna);
    }
}

class MP3Player{
    int momentalen_indeks=0;
    List<Song> playlista;
    Song momentalna_pesna;

    State state=new NEPejPesnaState(this);


    public MP3Player(List<Song> playlista) {
        this.playlista = playlista;
        this.momentalna_pesna=playlista.get(0);
    }

    @Override
    public String toString() {
        return "MP3Player{" +
                "currentSong = " + momentalen_indeks +
                ", songList = " + playlista +
                '}';
    }


    public void pressPlay() {
        state.pressPlay();
    }

    public void printCurrentSong() {
        state.printCurrentSong();
    }

    public void pressStop() {
        state.pressStop();
    }

    public void pressREW() {
        state.pressREW();
    }

    public void pressFWD() {
        state.pressFWD();
    }
}

public class PatternTest {
    public static void main(String args[]) {
        List<Song> listSongs = new ArrayList<Song>();
        listSongs.add(new Song("first-title", "first-artist"));
        listSongs.add(new Song("second-title", "second-artist"));
        listSongs.add(new Song("third-title", "third-artist"));
        listSongs.add(new Song("fourth-title", "fourth-artist"));
        listSongs.add(new Song("fifth-title", "fifth-artist"));
        MP3Player player = new MP3Player(listSongs);


        System.out.println(player.toString());
        System.out.println("First test");


        player.pressPlay();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Second test");


        player.pressStop();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Third test");


        player.pressFWD();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
    }
}

//Vasiot kod ovde
