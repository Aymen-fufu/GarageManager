package dao;

import model.Client;
import model.Vehicule;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.DatabaseConnection;

public class VehiculeDAO {

    public void ajouter(Vehicule vehicule) throws SQLException{

        String sql = "INSERT INTO Vehicule"+
                "(immatriculation, modele, marque, kilometrage)" +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehicule.getImmatriculation());
            ps.setString(2, vehicule.getModele());
            ps.setString(3, vehicule.getMarque());
            ps.setInt(4, vehicule.getKilometrage());

            ps.executeUpdate();
        }
    }

    public void modifier (Vehicule vehicule) throws SQLException{

        String sql = "UPDATE Vehicule\n" +
                "SET immatriculation = ?, modele = ?, marque = ?, kilometrage = ?\n" +
                "WHERE vehicule_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehicule.getImmatriculation());
            ps.setString(2, vehicule.getModele());
            ps.setString(3, vehicule.getMarque());
            ps.setInt(4, vehicule.getKilometrage());

        }
    }

    public Vehicule rechercherParImmatriculation(String immatriculation) throws SQLException {

        String sql = "SELECT * FROM Vehicule WHERE vehicule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, immatriculation);
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    Vehicule vehicule = new Vehicule();

                    vehicule.setId(rs.getInt("vehicule_id"));
                    vehicule.setImmatriculation(rs.getString("immatriculation"));
                    vehicule.setModele(rs.getString("modele"));
                    vehicule.setMarque(rs.getString("marque"));
                    vehicule.setKilometrage(rs.getInt("kilometrage"));

                }
            }
        }
        return null;
    }

}
