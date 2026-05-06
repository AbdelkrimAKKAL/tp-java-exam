package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Partie4 {
    // Lambdas
    private final Function<Trip, String> getCityKey = Trip::city;

    // exo 10
    public double totalRevenueSequential(List<Trip> trips) {
        return trips.stream()
                .mapToDouble(Trip::price)
                .sum();
    }

    // exo 11
    public double totalRevenueParallel(List<Trip> trips) {
        return trips.parallelStream()
                .mapToDouble(Trip::price)
                .sum();
    }

    // exo 12
    public Map<String, Long> countByCityParallel(List<Trip> trips) {
        return trips.parallelStream()
                .collect(Collectors.groupingBy(
                        getCityKey,
                        Collectors.counting()
                ));
    }

    // exo 13
    public List<Trip> premiumTripsParallel(List<Trip> trips) {
        Predicate<Trip> isPremium = trip ->
                trip.price() > 30 && trip.rating() > 4;

        return trips.parallelStream()
                .filter(isPremium)
                .collect(Collectors.toList());
    }
}
