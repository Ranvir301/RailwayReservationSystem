package booking;

public class PassengerService {

    private final PassengerDAO dao = new PassengerDAO();

    public int save(Passenger p) throws java.sql.SQLException {
        return dao.add(p);
    }
}
