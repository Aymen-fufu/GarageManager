package dao;


import model.Devis;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DevisDao {

    public void ajouter(Devis devis) throws SQLException{

        String sql = "INSERT INTO Devis" +
                "(date_creation, statut)" +
                "VALUES (?, ?)";

        try(Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, devis.getDateCreation());
            ps.setBoolean(2, devis.getStatut());

            ps.executeUpdate();
        }
    }

    public void modifier(Devis devis)throws SQLException{




        String sql = "UPDATE Devis\n" +
                "SET date_creation = ?, statut = ?\n" +
                "WHERE devis_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setDate(1, devis.getDateCreation());
            ps.setBoolean(2, devis.getStatut());

        }
    }

    public List<Devis> rechercherTous() throws SQLException{

        List<Devis> devisS = new ArrayList<>();
        String sql = "SELECT * FROM Client";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()){
                Devis devis = new Devis();

                devis.setId(rs.getInt("devis_id"));
                devis.setDateCreation(rs.getDate("date_creation"));
                devis.setStatut(rs.getBoolean("statut"));

                devisS.add(devis);

            }
        }
        return devisS;
    }
    
}
