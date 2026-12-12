
package booking;

import java.sql.Date;

public class BookingController {

    private final BookingService service = new BookingService();

    public String book(int u, int t, Passenger p, Date d) {
        return service.book(u, t, p, d);
    }

    public boolean cancel(int u, String pnr) {
        return service.cancel(u, pnr);
    }

    public void history(int u) {
        service.history(u);
    }
}
