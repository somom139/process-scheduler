package dao;

import model.Process;
import util.DBConnection;
import java.sql.*;

public class ProcessDAOImpl implements ProcessDAO {

    public void add(Process p) {
        String sql = "INSERT INTO process(pid, burst) VALUES(?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.pid);
            ps.setInt(2, p.burstTime);
            ps.executeUpdate();
            System.out.println("Process added.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void getAll() {
        String sql = "SELECT * FROM process";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    "PID: " + rs.getInt("pid") +
                    " Burst: " + rs.getInt("burst")
                );
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void runFCFS() {
        String sql = "SELECT * FROM process";
        int time = 0;

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int pid = rs.getInt("pid");
                int bt = rs.getInt("burst");
                System.out.println(
                    "Process " + pid +
                    " runs from " + time +
                    " to " + (time + bt)
                );
                time += bt;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
