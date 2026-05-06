
import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;
import factory.TripFactory;
import models.Trip;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Générer les données de test
        List<Trip> trips = TripFactory.generateTrips(1000);

        // init
        Partie1 partie1 = new Partie1();
        Partie2 partie2 = new Partie2();
        Partie3 partie3 = new Partie3();
        Partie4 partie4 = new Partie4();

        // PARTIE 1
        System.out.println("PARTIE 1");
        System.out.println("─────────────────────────────────────────");

        long longExpensiveCount = partie1.longAndExpensiveTrips(trips).size();
        System.out.println(" Trajets longs et chers (>10km, >20€): " + longExpensiveCount);

        long badTripsCount = partie1.badTrips(trips).size();
        System.out.println(" Mauvais trajets (rating<3): " + badTripsCount);

        long recentTripsCount = partie1.recentTrips(trips).size();
        System.out.println(" Trajets récents (aujourd'hui/hier): " + recentTripsCount);

        // PARTIE 2
        System.out.println("\nPARTIE 2");
        System.out.println("─────────────────────────────────────────");

        Map<String, Long> cityCount = partie2.countByCity(trips);
        System.out.println("Trajets par ville: " + cityCount);

        Map<String, Double> driverRevenue = partie2.revenueByDriver(trips);
        System.out.println("Nombre de chauffeurs uniques: " + driverRevenue.size());
        double totalRevenue = driverRevenue.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("Revenu total: " + String.format("%.2f€", totalRevenue));

        Map<String, Double> avgDuration = partie2.avgDurationByCity(trips);
        System.out.println("Durée moyenne par ville:");
        avgDuration.forEach((city, duration) ->
                System.out.println("-" + city + ": " + String.format("%.2f", duration) + " min")
        );

        // PARTIE 3
        System.out.println("\nPARTIE 3");
        System.out.println("─────────────────────────────────────────");

        List<Trip> top10 = partie3.top10ExpensiveTrips(trips);
        System.out.println("Top 10 trajets chers: " + top10.size() + " trajets");
        if (!top10.isEmpty()) {
            System.out.println("Le plus cher: " + String.format("%.2f€", top10.get(0).price()));
        }

        partie3.bestTrip(trips).ifPresent(trip ->
                System.out.println("Meilleur trajet: Note = " + trip.rating() + "/5")
        );

        // PARTIE 4
        System.out.println("\nPARTIE 4 ");
        System.out.println("─────────────────────────────────────────");

        long startSeq = System.currentTimeMillis();
        double revenuSeq = partie4.totalRevenueSequential(trips);
        long timeSeq = System.currentTimeMillis() - startSeq;
        System.out.println("Revenu total (séquentiel): " + String.format("%.2f€", revenuSeq));
        System.out.println("Temps: " + timeSeq + "ms");

        long startPar = System.currentTimeMillis();
        double revenuPar = partie4.totalRevenueParallel(trips);
        long timePar = System.currentTimeMillis() - startPar;
        System.out.println("Revenu total (parallèle): " + String.format("%.2f€", revenuPar));
        System.out.println("Temps: " + timePar + "ms");

        Map<String, Long> cityCountPar = partie4.countByCityParallel(trips);
        System.out.println("Trajets par ville (parallèle): " + cityCountPar);

        long premiumCount = partie4.premiumTripsParallel(trips).size();
        System.out.println("Trajets premium (>30€, >4★) parallèle: " + premiumCount);

        // RESUMER
        System.out.println("Resumer");
        System.out.println("Total trajets traités: " + trips.size());
        System.out.println("Différence temps (séq vs par): " + (timeSeq - timePar) + "ms");
    }
}