package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Partie2 {

    // LAMBDAS
    private final Function<Trip, String> getCityKey = Trip::city;
    private final Function<Trip, String> getDriverKey = Trip::driverId;

    // EXERCICES

     // exo 4
    public Map<String, Long> countByCity(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        getCityKey,
                        Collectors.counting()
                ));
    }

    // exo 5
    public Map<String, Double> revenueByDriver(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        getDriverKey,
                        Collectors.summingDouble(Trip::price)
                ));
    }

    // exo 6

    public Map<String, Double> avgDurationByCity(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        getCityKey,
                        Collectors.averagingDouble(Trip::durationMin)
                ));
    }
}