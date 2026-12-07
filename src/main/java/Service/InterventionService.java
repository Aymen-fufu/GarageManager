package Service;

import model.Intervention;
import dao.InterventionDAO;
import java.sql.SQLException;
import java.util.List;


public class InterventionService {

    private final InterventionDAO interventionDAO;

    public InterventionService(InterventionDAO interventionDAO) {
        this.interventionDAO = interventionDAO;
    }


    public void ajouterIntervention(Intervention intervention) throws SQLException {

        if(intervention == null){
            throw new IllegalArgumentException("L'intervention est obligatoire");
        }

        if(intervention.getDateEntree() == null){
            throw new IllegalArgumentException("La date d'entree est obligatoire");
        }
    }

    public void modifierIntervention(Intervention intervention) throws SQLException{

        if (intervention == null || intervention.getId()<=0){
            throw new IllegalArgumentException("Intervention invalide");
        }

        if (intervention.getDateEntree() == null){
            throw new IllegalArgumentException("La date d'entree est obligatoire");
        }

        interventionDAO.modifier(intervention);
    }

    public List<Intervention> obtenirInterventions() throws SQLException {
        return interventionDAO.rechercherTous();
    }

}
