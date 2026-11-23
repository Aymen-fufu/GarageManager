package dao;

import model.Client;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.DatabaseConnection;

public class ClientDAO {

    public void ajouter(Client client) throws SQLException {

        String sql = "INSERT INTO Client" +
                     "(nom, prenom, telephone, email)" +
                     "VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getPrenom());
            ps.setString(2, client.getNom());
            ps.setInt(3, client.getTelephone());
            ps.setString(4, client.getEmail());

            ps.executeUpdate();
        }
    }

    public void modifier(Client client)throws SQLException{

        String sql = "UPDATE Client\n" +
                     "SET prenom = ?, nom = ?, telephone = ?, email = ?\n" +
                     "WHERE client_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, client.getPrenom());
            ps.setString(2, client.getNom());
            ps.setInt(3, client.getTelephone());
            ps.setString(4, client.getEmail());
            ps.setInt(5, client.getId());
        }
    }

    public Client rechercherParNom(String nom) throws SQLException {

        String sql = "SELECT * FROM Client WHERE client_id = ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(2, nom);
            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Client client = new Client();

                    client.setId(rs.getInt("client_id"));
                    client.setNom(rs.getString("nom"));
                    client.setPrenom(rs.getString("prenom"));
                    client.setTelephone(rs.getInt("telephone"));
                    client.setEmail(rs.getString("email"));
                    client.setActif(rs.getBoolean("actif"));

                    return client;
                }

            }
        }
        return null;
    }

    public List<Client> rechercherTous() throws SQLException {

        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM Client";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Client client = new Client();

                client.setId(rs.getInt("client_id"));
                client.setNom(rs.getString("nom"));
                client.setPrenom(rs.getString("prenom"));
                client.setTelephone(rs.getInt("telephone"));
                client.setEmail(rs.getString("email"));
                client.setActif(rs.getBoolean("actif"));

                clients.add(client);
            }
        }
        return clients;
    }

    public void desactiver(int id) throws SQLException{

        String sql = "UPDATE Client\n" +
                     "SET actif = 0\n" +
                     "WHERE client_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }



}
