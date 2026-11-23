package dao;


import model.Intervention;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.DatabaseConnection;

public class InterventionDAO {

    public void ajouter(Intervention intervention) throws SQLException{

        String sql = "INSERT INTO Intervention" +
                "(dateEntree, dateSortie, descriptionPanne, diagnostic, statut)" +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setDate(1, intervention.getDateEntree());
            ps.setDate(1, intervention.getDateSortie());
            ps.setString(3, intervention.getDescriptionPanne());
            ps.setString(4, intervention.getDiagnostic());
            ps.setBoolean(5, intervention.getStatut());

            ps.executeUpdate();
        }
    }

    public void modifier(Intervention intervention) throws SQLException {

        String sql = "UPDATE Intervention\n" +
                "SET DateEntree = ?, DateSortie = ?, descriptionPanne  = ?, Diagnostic = ?, Statut = ?\n" +
                "WHERE intervention_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, intervention.getDateEntree());
            ps.setDate(1, intervention.getDateSortie());
            ps.setString(3, intervention.getDescriptionPanne());
            ps.setString(4, intervention.getDiagnostic());
            ps.setBoolean(5, intervention.getStatut());
            ps.setInt(6, intervention.getId());
        }
    }

    public List<Intervention> rechercherTous() throws SQLException{

        List<Intervention> interventions = new ArrayList<>();
        String sql = "SELECT * FROM Intervention";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()){

            while (rs.next()){
                Intervention intervention = new Intervention();

                intervention.setId(rs.getInt("intervention_id"));
                intervention.setDateEntree(rs.getDate("dateEntree"));
                intervention.setDateSortie(rs.getDate("dateSortie"));
                intervention.setDescriptionPanne(rs.getString("descriptionPanne"));
                intervention.setDiagnostic(rs.getString("diagnostic"));
                intervention.setStatut(rs.getBoolean("statut"));
            }
        }
        return interventions;
    }

}
