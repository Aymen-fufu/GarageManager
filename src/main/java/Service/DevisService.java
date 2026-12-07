package Service;

import model.Devis;
import dao.DevisDao;
import java.sql.SQLException;
import java.util.List;

public class DevisService {

    private final DevisDao devisDao;

    public DevisService(DevisDao devisDao) {this.devisDao = devisDao;}

    public void ajouterDevis (Devis devis) throws SQLException {

        if(devis == null){
            throw new IllegalArgumentException("Le devis est obligatoire");
        }

        if(devis.getDateCreation() == null){
            throw new IllegalArgumentException("La date est obbligatoire");
        }

        devisDao.ajouter(devis);
    }


    

    public List<Devis> obtenirDevis() throws SQLException {
        return devisDao.rechercherTous();
    }


    public void modifierDevis(Devis devis) throws SQLException{

        if(devis == null || devis.getId()<=0){
            throw new IllegalArgumentException("Le devis est invalide");
        }

        if (devis.getDateCreation() == null){
            throw new IllegalArgumentException("La date est obbligatoire");
        }
        devisDao.modifier(devis);
    }


}
