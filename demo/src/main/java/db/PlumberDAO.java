package db;

import model.Plumber;
import java.sql.*;
import java.util.ArrayList;

/**
 * PlumberDAO
 * ----------
 * Handles all database operations related to plumbers.
 */
public class PlumberDAO {

    /**
     * addPlumber()
     * -------------
     * Inserts a new plumber into the database.
     */
    public boolean addPlumber(Plumber plumber) {
        String sql = "INSERT INTO plumbers(name, phone, experience, specialization, availability) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, plumber.getName());
            stmt.setString(2, plumber.getPhone());
            stmt.setInt(3, plumber.getExperience());
            stmt.setString(4, plumber.getSpecialization());
            stmt.setString(5, plumber.getAvailability());

            int rows = stmt.executeUpdate();

            return rows > 0; // true if insert successful

        } catch (SQLException e) {
            System.out.println("Error adding plumber: " + e.getMessage());
            return false;
        }
    }

    /**
     * updateAvailability()
     * ---------------------
     * Updates plumber's availability status.
     * Example: Available, Busy, On Leave
     */
    public boolean updateAvailability(int plumberId, String availability) {

        String sql = "UPDATE plumbers SET availability = ? WHERE plumber_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, availability);
            stmt.setInt(2, plumberId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Availability update failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * getAvailablePlumbers()
     * -----------------------
     * Fetches all plumbers whose availability = 'Available'.
     * Useful when assigning a plumber to a job.
     */
    public ArrayList<Plumber> getAvailablePlumbers() {

        ArrayList<Plumber> list = new ArrayList<>();

        String sql = "SELECT * FROM plumbers WHERE availability = 'Available'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Plumber plumber = new Plumber();

                plumber.setPlumberId(rs.getInt("plumber_id"));
                plumber.setName(rs.getString("name"));
                plumber.setPhone(rs.getString("phone"));
                plumber.setExperience(rs.getInt("experience"));
                plumber.setSpecialization(rs.getString("specialization"));
                plumber.setAvailability(rs.getString("availability"));

                list.add(plumber);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching available plumbers: " + e.getMessage());
        }

        return list;
    }

    /**
     * getPlumberById()
     * -----------------
     * Gets details of a single plumber using ID.
     */
    public Plumber getPlumberById(int plumberId) {

        String sql = "SELECT * FROM plumbers WHERE plumber_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, plumberId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Plumber plumber = new Plumber();

                plumber.setPlumberId(rs.getInt("plumber_id"));
                plumber.setName(rs.getString("name"));
                plumber.setPhone(rs.getString("phone"));
                plumber.setExperience(rs.getInt("experience"));
                plumber.setSpecialization(rs.getString("specialization"));
                plumber.setAvailability(rs.getString("availability"));

                return plumber;
            }

        } catch (SQLException e) {
            System.out.println("Error fetching plumber: " + e.getMessage());
        }

        return null;
    }
    /**
 * loginPlumber()
 * ----------------
 * A plumber logs in using phone number.
 * Password is a global fixed value: "plumber123"
 * 
 * Returns Plumber object if phone exists, otherwise null.
 */
public Plumber loginPlumber(String phone) {

    String sql = "SELECT * FROM plumbers WHERE phone = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, phone);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Plumber plumber = new Plumber();

            plumber.setPlumberId(rs.getInt("plumber_id"));
            plumber.setName(rs.getString("name"));
            plumber.setPhone(rs.getString("phone"));
            plumber.setExperience(rs.getInt("experience"));
            plumber.setSpecialization(rs.getString("specialization"));
            plumber.setAvailability(rs.getString("availability"));

            return plumber;  // plumber found
        }

    } catch (SQLException e) {
        System.out.println("Error in plumber login: " + e.getMessage());
    }

    return null; // plumber not found
}
/**
 * getAllPlumbers()
 * ----------------
 * Returns all plumbers (admin view).
 */
public ArrayList<Plumber> getAllPlumbers() {
    ArrayList<Plumber> list = new ArrayList<>();
    String sql = "SELECT * FROM plumbers ORDER BY plumber_id DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Plumber p = new Plumber();
            p.setPlumberId(rs.getInt("plumber_id"));
            p.setName(rs.getString("name"));
            p.setPhone(rs.getString("phone"));
            p.setExperience(rs.getInt("experience"));
            p.setSpecialization(rs.getString("specialization"));
            p.setAvailability(rs.getString("availability"));
            list.add(p);
        }

    } catch (SQLException e) {
        System.out.println("Error fetching plumbers: " + e.getMessage());
    }

    return list;
}


}
