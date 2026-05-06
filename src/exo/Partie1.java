package exo;

import models.Trip;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Partie1 {

    // Lambdas
    private final Predicate<Trip> isLongAndExpensive = trip ->
            trip.distanceKm() > 10 && trip.price() > 20;

    private final Predicate<Trip> isBadTrip = trip ->
            trip.rating() < 3;

    private final Predicate<Trip> isRecentTrip = trip -> {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);
        LocalDate tripDate = trip.startTime().toLocalDate();
        return tripDate.equals(today) || tripDate.equals(yesterday);
    };

    // Exercices

   // exo 1
    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isLongAndExpensive)
                .collect(Collectors.toList());
    }

    // exo 2
    public List<Trip> badTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isBadTrip)
                .collect(Collectors.toList());
    }

    // exo 3
    public List<Trip> recentTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isRecentTrip)
                .collect(Collectors.toList());
    }
}