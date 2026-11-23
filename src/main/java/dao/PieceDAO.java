package dao;

import model.Client;
import model.Piece;
import java.net.PortUnreachableException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.DatabaseConnection;

public class PieceDAO {

    public void ajouter(Piece piece) throws SQLException {

        String sql = "INSERT INTO Piece" +
                "(designation, prix, quantite_stock, reference, seuil_alerte)" +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, piece.getDesignation());
            ps.setInt(2, piece.getPrix());
            ps.setInt(3, piece.getQuantiteStock());
            ps.setString(4, piece.getReference());
            ps.setInt(5, piece.getSeuilAlerte());

            ps.executeUpdate();
        }
    }

    public void modifier(Piece piece) throws SQLException {

        String sql = "UPDATE Piece\n" +
                "SET designation = ?,  prix = ?, quantite_stock = ?, reference = ?, seuil_alerte = ?\n" +
                "WHERE piece_id = ?\n";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, piece.getDesignation());
            ps.setInt(2, piece.getPrix());
            ps.setInt(3, piece.getQuantiteStock());
            ps.setString(4, piece.getReference());
            ps.setInt(5, piece.getSeuilAlerte());
        }
    }

    public Piece rechercherParId (Integer id) throws SQLException {

        String sql = "SELECT * FROM Piece WHERE piece_id = ?";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Piece piece = new Piece();

                    piece.setId(rs.getInt("piece_id"));
                    piece.setDesignation(rs.getString("designation"));
                    piece.setPrix(rs.getInt("prix"));
                    piece.setQuantiteStock(rs.getInt("quantite_stock"));
                    piece.setReference(rs.getString("reference"));
                    piece.setSeuilAlerte(rs.getInt("seuil_alerte"));

                    return piece;
                }
            }


        }
        return null;
    }

    public List<Piece> rechercherTous() throws SQLException{

        List<Piece> pieces = new ArrayList<>();
        String sql = "SELECT * FRON Piece";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()){

            while (rs.next()){
                Piece piece = new Piece();

                piece.setId(rs.getInt("piece_id"));
                piece.setDesignation(rs.getString("designation"));
                piece.setPrix(rs.getInt("prix"));
                piece.setQuantiteStock(rs.getInt("quantite_stock"));
                piece.setReference(rs.getString("reference"));
                piece.setSeuilAlerte(rs.getInt("seuil_alerte"));

                pieces.add(piece);

            }
        }

        return pieces;
    }

}
