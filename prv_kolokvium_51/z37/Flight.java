package z37;

public class Flight {
    private String from;
    private String to;
    private int time;
    private int duration;

    public Flight(String from, String to, int time, int duration) {
        this.from = from;
        this.to = to;
        this.time = time;
        this.duration = duration;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public int getTime() {
        return time;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        int trgnuvanje_chasa=duration/60;
        int trgnuvanje_minuti=duration%60;

        return from+"-"+to+" "+trgnuvanje_chasa+"h "+trgnuvanje_minuti+"m "+duration;
    }
}
