import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    private Connection conn;

    public EtudiantDAO(Connection conn) {
        this.conn = conn;
    }

    public void add(Etudiant e) {
        String sql =
            "INSERT INTO etudiants (nom, note, filiere) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setDouble(2, e.getNote());
            ps.setString(3, e.getFiliere());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public Etudiant findById(int id) {
        String sql = "SELECT * FROM etudiants WHERE id = ?";
        Etudiant e = null;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("note"),
                        rs.getString("filiere")
                );
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return e;
    }

    public List<Etudiant> findAll() {
        List<Etudiant> list = new ArrayList<>();
        String sql = "SELECT * FROM etudiants";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Etudiant e = new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("note"),
                        rs.getString("filiere")
                );
                list.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public void update(Etudiant e) {
        String sql =
            "UPDATE etudiants SET nom=?, note=?, filiere=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setDouble(2, e.getNote());
            ps.setString(3, e.getFiliere());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM etudiants WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
