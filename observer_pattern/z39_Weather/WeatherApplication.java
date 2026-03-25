package z39_Weather;

import java.util.*;
import java.util.stream.Collectors;

interface Subscriber{
    void update(float temprerature,float humidity, float pressure);

    int red();
}

class CurrentConditionsDisplay implements Subscriber{
    float temperature;
    float humidity;

    public CurrentConditionsDisplay(WeatherDispatcher weatherDispatcher) {
        weatherDispatcher.register(this);

        this.temperature=0.0F;
        this.humidity=0.0F;

    }

    @Override
    public void update(float temperature,float humidity, float pressure) {
        this.temperature=temperature;
        this.humidity=humidity;
        System.out.println(String.format("Temperature: %.1fF\nHumidity: %.1f%%",  temperature, humidity));

    }

    @Override
    public int red() {
        return 1;
    }
}

class ForecastDisplay implements Subscriber{

    float pressure;

    public ForecastDisplay(WeatherDispatcher weatherDispatcher) {
        weatherDispatcher.register(this);
        this.pressure= 0.0F;
    }

    @Override
    public void update(float temprerature,float humidity, float pressure) {
        String info;
        if (pressure>this.pressure){
            info="Improving";
        }
        else if(pressure==this.pressure){
            info="Same";
        }
        else {
            info="Cooler";
        }

        this.pressure=pressure;

        System.out.println("Forecast: "+info);
    }

    @Override
    public int red() {
        return 2;
    }
}





class WeatherDispatcher{
//    Set<Subscriber> subscribers = new HashSet<Subscriber>();
//
//    public WeatherDispatcher() {
//        this.subscribers=new HashSet<Subscriber>();
//    }
    Set<Subscriber> subscribers;

    public WeatherDispatcher() {
        this.subscribers=new LinkedHashSet<>();
    }

    public void setMeasurements(float temprerature,float humidity, float pressure){
        subscribers=subscribers.stream().sorted(Comparator.comparing(Subscriber::red)).collect(Collectors.toCollection(LinkedHashSet::new));
        for (Subscriber s:subscribers){
            s.update(temprerature,humidity,pressure);
        }
        System.out.println();
    }

    public void register(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void remove(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }
}


public class WeatherApplication {

    public static void main(String[] args) {
        WeatherDispatcher weatherDispatcher = new WeatherDispatcher();

        CurrentConditionsDisplay currentConditions = new CurrentConditionsDisplay(weatherDispatcher);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherDispatcher);

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            String[] parts = line.split("\\s+");
            weatherDispatcher.setMeasurements(Float.parseFloat(parts[0]), Float.parseFloat(parts[1]), Float.parseFloat(parts[2]));
            if(parts.length > 3) {
                int operation = Integer.parseInt(parts[3]);
                if(operation==1) {
                    weatherDispatcher.remove(forecastDisplay);
                }
                if(operation==2) {
                    weatherDispatcher.remove(currentConditions);
                }
                if(operation==3) {
                    weatherDispatcher.register(forecastDisplay); //problem poke pati ako zato LinkedhashSet
                }
                if(operation==4) {
                    weatherDispatcher.register(currentConditions);
                }

            }
        }
    }
}