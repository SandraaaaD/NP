package telCoAud;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Sostojbi: Initialazed, InProgress, Puased, Ended
interface ICallState { //interfejs od koj ke nasledva sekoja sostojba
    void answer(long timestamp);
    void end(long timestamp);
    void pause(long timestamp);
    void resume(long timestamp);

    //sekoja sostojba gi ima ovie metodi(ama se razlichni vo sekoja sostojba zato i go koristime ovoj pattern)
}

abstract class CallState implements ICallState { //abstrakna klasa od koja ke nasleva sekoj sekoja sostojba
    Call call; //objekt so sostojbi sodrzhi
    // za da mozhe da menvame call.satate=new StateNekoja

    public CallState(Call call) {
        this.call = call;
    }

    //sekoj state sodrzhi obj od gl klasa za da mu ja menva sostojabata i prom
    //ovverride na akcite
}

class IdleState extends CallState {

    public IdleState(Call call) {
        super(call);
    }

    @Override
    public void answer(long timestamp) { System.out.println("Invalid action"); }
    @Override
    public void end(long timestamp) { System.out.println("Invalid action"); }
    @Override
    public void pause(long timestamp) { System.out.println("Invalid action"); }
    @Override
    public void resume(long timestamp) { System.out.println("Invalid action"); }
}

class RingingState extends CallState {

    public RingingState(Call call) {
        super(call);
    }

    @Override
    public void answer(long timestamp) {
        this.call.start=timestamp;
        this.call.state = new InProgressState(this.call);

    }

    @Override
    public void end(long timestamp) {
        this.call.end=timestamp;
        this.call.state = new IdleState(this.call);
    }

    @Override
    public void pause(long timestamp) {
        System.out.println("Invalid action");
    }

    @Override
    public void resume(long timestamp) {
        System.out.println("Invalid action");
    }
}

class InProgressState extends CallState {

    public InProgressState(Call call) {
        super(call);
    }

    @Override
    public void answer(long timestamp) {
        System.out.println("Invalid action");
    }

    @Override
    public void end(long timestamp) {
        this.call.end=timestamp;
        this.call.state = new IdleState(this.call);
    }

    @Override
    public void pause(long timestamp) {
        this.call.holdEndedAt=timestamp;

        this.call.state = new PausedState(this.call);
    }

    @Override
    public void resume(long timestamp) {
        System.out.println("Invalid action");
    }
}

class PausedState extends CallState {

    public PausedState(Call call) {
        super(call);
    }

    @Override
    public void answer(long timestamp) {
        System.out.println("Invalid action");
    }

    @Override
    public void end(long timestamp) {

        this.call.end=timestamp;

        this.call.state = new IdleState(this.call);
    }

    @Override
    public void pause(long timestamp) {
        System.out.println("Invalid action");
    }

    @Override
    public void resume(long timestamp) {
        this.call.holdEndedAt=timestamp;

        this.call.state = new InProgressState(this.call);
    }
}


class Call { //kontext klasata sho sodrzhi sostojba
    CallState state=new RingingState(this); //osnovnata sostojba

    String uuid;
    String dialer;
    String receiver;
    long timestamp;

    long start=0;
    long end=0;
    long holdStartedAt=0;
    long holdEndedAt=0;

    public Call(String uuid, String dialer, String receiver, long timestamp) {
        this.uuid = uuid;
        this.dialer = dialer;
        this.receiver = receiver;
        this.timestamp = timestamp;
    }

    void update(long timestamp, String action) {//znachi da mu ja smenish akciajta sho se deshava, zavisno od sostojbata ke se spravi razlcihno
        switch (action) {
            case "ANSWER":
                state.answer(timestamp);
                break;
            case "HOLD":
                state.pause(timestamp);
                break;
            case "END":
                state.end(timestamp);
                break;
            case "RESUME":
                state.resume(timestamp);
                break;
        }
    }
}

class TelcoApp {

    Map<String, Call> calls = new HashMap<>(); //oti ni kazhva na koj konkreten povik koja akcija da ja naprajme

    public void addCall(String uuid, String dialer, String receiver, long timestamp) {
        calls.put(uuid, new Call(uuid, dialer, receiver, timestamp));
    }

    public void updateCall(String uuid, long timestamp, String action) {
        calls.get(uuid).update(timestamp, action);
    }

    public void printChronologicalReport() {

    }

    public void printReportByDuration() {

    }
}

public class TelcoTest2 {
    public static void main(String[] args) {
        TelcoApp app = new TelcoApp();

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split("\\s+");
            String command = parts[0];

            if (command.equals("addCall")) {
                String uuid = parts[1];
                String dialer = parts[2];
                String receiver = parts[3];
                long timestamp = Long.parseLong(parts[4]);
                app.addCall(uuid, dialer, receiver, timestamp);
            } else if (command.equals("updateCall")) {
                String uuid = parts[1];
                long timestamp = Long.parseLong(parts[2]);
                String action = parts[3];
                app.updateCall(uuid, timestamp, action);
            } else if (command.equals("printChronologicalReport")) {
//                String phoneNumber = parts[1];
                app.printChronologicalReport();
            } else if (command.equals("printReportByDuration")) {
//                String phoneNumber = parts[1];
                app.printReportByDuration();
            } else {
//                app.printCallsDuration();
            }
        }

    }
}
