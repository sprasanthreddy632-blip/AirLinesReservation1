import java.sql.*;

public class ReservationDAO {

    public boolean bookTicket(String name, String flight, String src, String dest) {

        String sql = "INSERT INTO reservations(passenger_name, flight_no, source, destination) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, flight);
            ps.setString(3, src);
            ps.setString(4, dest);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
            return false;
        }
    }

    public boolean cancelTicket(String name) {

        String sql = "DELETE FROM reservations WHERE passenger_name=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Cancellation error: " + e.getMessage());
            return false;
        }
    }
}
