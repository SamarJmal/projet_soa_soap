package sc_dataacc;

import sc_model.Salle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalleDA {

    @FunctionalInterface
    private interface SqlWork<T> {
        T run(Connection c) throws SQLException;
    }

    private <T> T withConnection(SqlWork<T> work) {
        try (Connection c = DBConnection.getConnection()) {
            return work.run(c);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur BD : " + e.getMessage(), e);
        }
    }

    private boolean update(String sql, Object... params) {
        return withConnection(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (int i = 0; i < params.length; i++) {
                    ps.setObject(i + 1, params[i]);
                }
                return ps.executeUpdate() > 0;
            }
        });
    }

    private Salle map(ResultSet rs) throws SQLException {
        Salle s = new Salle();
        s.setId(rs.getInt("id"));
        s.setNom(rs.getString("nom"));
        s.setCapacite(rs.getInt("capacite"));
        s.setDisponible(rs.getBoolean("disponible"));
        return s;
    }

    public List<Salle> getAll() {
        return withConnection(c -> {
            List<Salle> list = new ArrayList<>();
            String sql = "SELECT id, nom, capacite, disponible FROM salles ORDER BY id";
            try (PreparedStatement ps = c.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
            return list;
        });
    }

    public Salle getById(int id) {
        return withConnection(c -> {
            String sql = "SELECT id, nom, capacite, disponible FROM salles WHERE id = ?";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? map(rs) : null;
                }
            }
        });
    }

    public boolean ajouter(String nom, int capacite) {
        return update("INSERT INTO salles (nom, capacite, disponible) VALUES (?, ?, TRUE)",
                nom, capacite);
    }

    public boolean changerEtat(int id) {
        return update("UPDATE salles SET disponible = NOT disponible WHERE id = ?", id);
    }

    public boolean supprimer(int id) {
        return update("DELETE FROM salles WHERE id = ?", id);
    }
}