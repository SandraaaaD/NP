package izbori;

import java.util.*;
import java.util.concurrent.Flow;
import java.util.stream.Collectors;

interface Subscriber{
    void updateVotes(int unit, String pollId, String party, int votes, int totalVotersPerPoll, int totalVotersPerUnit);
    void printStatistics();
}

class VotersTurnoutApp implements Subscriber{
    Map<Integer, Integer> castedPerUnit;
    Map<Integer,Integer> totalPerUnit;



    @Override
    public void updateVotes(int unit, String pollId, String party, int votes, int totalVotersPerPoll, int totalVotersPerUnit) {
        castedPerUnit.putIfAbsent(unit,0);
        castedPerUnit.put(unit,castedPerUnit.get(unit)+votes);

        totalPerUnit.put(unit,totalVotersPerPoll);
    }

    @Override
    public void printStatistics() {

    }


}

class SeatsApp implements Subscriber{

    @Override
    public void updateVotes(int unit, String pollId, String party, int votes, int totalVotersPerPoll, int totalVotersPerUnit) {

    }

    @Override
    public void printStatistics(){

    }

}



class ElectionUnit{
    int unit;
    Map<String, Integer> votersByPoll;

    List<Subscriber> subscribers;

    ElectionUnit(int unit, Map<String, Integer> votersByPoll){
        this.unit=unit;
        this.votersByPoll=votersByPoll;
        this.subscribers=new ArrayList<>();
    }

    void addVotes(String pollId, String party, int votes) {
        int totalVotersPerPoll=votersByPoll.get(pollId);
        int totalVotersPerUnit=votersByPoll.values().stream().mapToInt(vr->vr.intValue()).sum();
        for (Subscriber subscriber:subscribers){
            subscriber.updateVotes(unit,pollId,party,votes,totalVotersPerPoll,totalVotersPerUnit);
        }
    }

    void subscribe(Subscriber subscriber){
        subscribers.add(subscriber);
    }

    void unsubscribe(Subscriber subscriber){
        subscribers.remove(subscriber);
    }


}


class VotesController{
    List<String> parties;
    Map<String, Integer> unitPerPoll;

    Map<Integer,ElectionUnit> election_units;
    VotesController(List<String> parties, Map<String, Integer> unitPerPoll){
        this.parties=parties;
        this.unitPerPoll=unitPerPoll;
        this.election_units=new HashMap<>();
    }

    void addElectionUnit(ElectionUnit electionUnit){
        election_units.put(electionUnit.unit,electionUnit);
    }

    void addVotes(String pollId, String party, int votes) throws InvalidVotesException{
        if (!parties.contains(party))
            throw new InvalidVotesException("ja nema partijata");

        int unit=unitPerPoll.get(pollId);
        election_units.get(unit).addVotes(pollId,party,votes);
    }
}



public class ElectionAppTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> parties = Arrays.stream(sc.nextLine().split("\\s+")).collect(Collectors.toList());
        Map<String, Integer> unitPerPoll = new HashMap<>();
        Map<Integer, ElectionUnit> electionUnitMap = new TreeMap<>();

        int totalUnits = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < totalUnits; i++) {
            Map<String, Integer> votersPerPoll = new HashMap<>();
            String line = sc.nextLine();
            String[] parts = line.split("\\s+");
            Integer unit = Integer.parseInt(parts[0]);
            for (int j = 1; j < parts.length; j += 2) {
                String pollId = parts[j];
                int voters = Integer.parseInt(parts[j + 1]);
                unitPerPoll.putIfAbsent(pollId, unit);
                votersPerPoll.put(pollId, voters);
            }

            electionUnitMap.putIfAbsent(unit, new ElectionUnit(unit, votersPerPoll));
        }
        VotesController controller = new VotesController(parties, unitPerPoll);

        electionUnitMap.values().forEach(controller::addElectionUnit);

        VotersTurnoutApp votersTurnoutApp = new VotersTurnoutApp();
        SeatsApp seatsApp = new SeatsApp();


        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split("\\s+");
            String testCase = parts[0];

            if (testCase.equals("subscribe")) { //Example: subscribe votersTurnoutApp 1
                int unit = Integer.parseInt(parts[1]);
                String app = parts[2];
                if (app.equals("votersTurnoutApp")) {
                    electionUnitMap.get(unit).subscribe(votersTurnoutApp);
                } else {
                    electionUnitMap.get(unit).subscribe(seatsApp);
                }
            } else if (testCase.equals("unsubscribe")) { //Example: unsubscribe votersTurnoutApp 1
                int unit = Integer.parseInt(parts[1]);
                String app = parts[2];
                if (app.equals("votersTurnoutApp")) {
                    electionUnitMap.get(unit).unsubscribe(votersTurnoutApp);
                } else {
                    electionUnitMap.get(unit).unsubscribe(seatsApp);
                }
            } else if (testCase.equals("addVotes")) { // Example: addVotes 1234 A 1000
                String pollId = parts[1];
                String party = parts[2];
                int votes = Integer.parseInt(parts[3]);
                try {
                    controller.addVotes(pollId, party, votes);
                } catch (InvalidVotesException e) {
                    System.out.println(e.getMessage());
                }
            } else if (testCase.equals("printStatistics")) {
                String app = parts[1];
                if (app.equals("votersTurnoutApp")) {
                    System.out.println("PRINTING STATISTICS FROM VOTERS TURNOUT APPLICATION");
                    votersTurnoutApp.printStatistics();
                } else {
                    System.out.println("PRINTING STATISTICS FROM SEATS APPLICATION");
                    seatsApp.printStatistics();
                }
            }
        }
    }
}
