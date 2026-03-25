package z37;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Airports {
    private List<Airport> airports;
    private List<Flight> flights;

    public Airports() {
        this.airports=new ArrayList<>();
        this.flights=new ArrayList<>();
    }

    public void addAirport(String name, String country, String code, int passengers){
        airports.add(new Airport(name,country,code,passengers));
    }

    public void addFlights(String from, String to, int time, int duration){
        flights.add(new Flight(from,to,time,duration));
    }

    public void showFlightsFromAirport(String code){

        Airport a=airports.stream().filter(airport -> airport.getCode().equals(code)).findFirst().orElse(null);
        System.out.print(a);
        flights.stream().filter(flight -> flight.getFrom().equals(code)).forEach(flight -> System.out.println(flight));
    }


}
