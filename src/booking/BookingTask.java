package booking;

public class BookingTask implements Runnable {

    private final BookingService service;
    private final int userId, trainId;
    private final Passenger passenger;
    private final java.sql.Date date;

    private String pnr;

    public BookingTask(BookingService s, int u, int t,
                       Passenger p, java.sql.Date d) {

        service = s;
        userId = u;
        trainId = t;
        passenger = p;
        date = d;
    }

    @Override
    public void run() {
        pnr = service.book(userId, trainId, passenger, date);
    }

    public String getPnr() {
        return pnr;
    }
}
