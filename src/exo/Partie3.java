package exo;

import models.Trip;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Partie3 {

    //  COMPARATEURS
    private final Comparator<Trip> byPrice =
            Comparator.comparingDouble(Trip::price).reversed();

    private final Comparator<Trip> byRating =
            Comparator.comparingDouble(Trip::rating).reversed();

    // EXERCICES

    // exo 7
    public List<Trip> top10ExpensiveTrips(List<Trip> trips) {
        return trips.stream()
                .sorted(byPrice)
                .limit(10)
                .collect(Collectors.toList());
    }

    // exo 8
    public Optional<Trip> bestTrip(List<Trip> trips) {
        return trips.stream()
                .max(byRating);
    }


    // exo 9: Retourne le comparateur pour prix
    public Comparator<Trip> getByPrice() {
        return byPrice;
    }


    // exo 9: Retourne le comparateur pour rating
    public Comparator<Trip> getByRating() {
        return byRating;
    }
}