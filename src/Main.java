import java.sql.*;
import java.util.*;
import java.io.FileWriter;
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/restoran";
        String user = "root";
        String password = "";

        Map<String, List<String>> data = new LinkedHashMap<>();

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT h.nama_hari, m.nama_makanan " +
                             "FROM makanan m JOIN hari h ON m.id_hari = h.id_hari " +
                             "ORDER BY h.id_hari")) {

            while (rs.next()) {
                String hari = rs.getString("nama_hari");
                String makanan = rs.getString("nama_makanan");
                data.computeIfAbsent(hari, k -> new ArrayList<>()).add(makanan);
            }

            String json = new Gson().toJson(data);
            System.out.println(json);

            try (FileWriter writer = new FileWriter("output.json")) {
                writer.write(json);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
