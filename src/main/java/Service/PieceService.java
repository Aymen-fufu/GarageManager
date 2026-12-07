package Service;

import model.Client;
import model.Piece;
import dao.PieceDAO;
import java.sql.SQLException;
import java.util.List;

public class PieceService {

    private final PieceDAO pieceDAO;

    public PieceService(PieceDAO pieceDAO) {this.pieceDAO = pieceDAO;}

    public void ajouterPiece(Piece piece) throws SQLException {

        if(piece == null){
            throw new IllegalArgumentException("La piece est obligatoire");
        }

        if(piece.getDesignation() == null || piece.getDesignation().isBlank()){
            throw new IllegalArgumentException("La designattion est obligatoire");
        }

        if(piece.getReference() == null || piece.getReference().isBlank()){
            throw new IllegalArgumentException("La reference est obligatoire");
        }
        pieceDAO.ajouter(piece);
    }

    public List<Piece> obtenirPiece() throws SQLException {
        return pieceDAO.rechercherTous();
    }


    public Piece rechercherPiece(int id) throws SQLException {

        if(id == 0){
            throw new IllegalArgumentException("Id manquant");
        }
        return pieceDAO.rechercherParId(id);
    }


    public void modifierPiece(Piece piece) throws SQLException {

        if(piece == null || piece.getId()<=0){
            throw new IllegalArgumentException("Piece invalide");
        }

        if(piece.getDesignation() == null || piece.getDesignation().isBlank()){
            throw new IllegalArgumentException("La designation est obligatoire");
        }

        if(piece.getReference() == null || piece.getReference().isBlank()){
            throw new IllegalArgumentException("La reference est obbligatoire");
        }
        
    }
}
