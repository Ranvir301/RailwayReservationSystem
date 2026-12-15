
package booking;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Ticket {

    private String pnr, status;
    private String passengerName, trainName, source, destination;
    private int userId, trainId, passengerId, seat;
    private Date journeyDate;
    private Time departureTime, arrivalTime;
    private BigDecimal fare, foodCharges;

    public Ticket(String pnr, String status, String passengerName,
            String trainName, String source, String destination,
            int userId, int trainId, int passengerId,
            Date journeyDate, int seat,
            BigDecimal fare, BigDecimal foodCharges,
            Time departureTime, Time arrivalTime) {

        this.pnr = pnr;
        this.status = status;
        this.passengerName = passengerName;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.userId = userId;
        this.trainId = trainId;
        this.passengerId = passengerId;
        this.journeyDate = journeyDate;
        this.seat = seat;
        this.fare = fare;
        this.foodCharges = foodCharges;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public String getPnr() {
        return pnr;
    }

    public int getUserId() {
        return userId;
    }

    public int getTrainId() {
        return trainId;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public Date getJourneyDate() {
        return journeyDate;
    }

    public int getSeat() {
        return seat;
    }

    public BigDecimal getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public void display() {

        BigDecimal total = fare.add(foodCharges);

        NumberFormat money = NumberFormat.getNumberInstance(
                Locale.forLanguageTag("en-IN")
        );

        money.setMaximumFractionDigits(2);

        String date = journeyDate.toLocalDate().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
        );

        System.out.println("###############################");
        System.out.println("PNR: " + pnr);
        System.out.println();
        System.out.println("Passenger: " + passengerName);
        System.out.println();
        System.out.println("Train: " + trainName + " (" + trainId + ")");
        System.out.println();
        System.out.println("Route: " + source + " --> " + destination);
        System.out.println();
        System.out.println("Journey date: " + date);
        System.out.println();

        System.out.println("Departure time: " + departureTime);
        System.out.println("Arrival time:   " + arrivalTime);
        System.out.println();

        System.out.println("Seat: " + seat);
        System.out.println();

        System.out.printf("%-20s %s%n", "Payment", "Amount");
        System.out.printf("%-20s ₹%s%n", "Ticket fare", money.format(fare));
        System.out.printf("%-20s ₹%s%n", "Food charges", money.format(foodCharges));
        System.out.printf("%-20s ₹%s%n", "Grand total", money.format(total));

        System.out.println();

        if ("CONFIRMED".equalsIgnoreCase(status)) {
            System.out.println("Booking Confirmed!");
        } else {
            System.out.println("Booking " + status + "!");
        }

        System.out.println("###############################");
        System.out.println();
    }
}
