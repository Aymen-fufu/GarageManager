package Service;

import model.Vehicule;
import dao.VehiculeDAO;
import java.sql.SQLException;


public class VehiculeService {

    private final VehiculeDAO vehiculeDAO;


    public VehiculeService(VehiculeDAO vehiculeDAO) throws SQLException {
        this.vehiculeDAO = vehiculeDAO;
    }

    public void ajouterVehicule(Vehicule vehicule) throws SQLException {

        if(vehicule == null){
            throw new IllegalArgumentException("Le vehicule est obligatoire");
        }

        if(vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isBlank() ){
            throw new IllegalArgumentException("L'immatriculation est obligatoire");
        }
        vehiculeDAO.ajouter(vehicule);
    }


    public void modifierVehicule(Vehicule vehicule) throws SQLException {

        if(vehicule == null || vehicule.getId()<=0){
            throw new IllegalArgumentException("Vehicule invalide");
        }

        if(vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isBlank()){
            throw new IllegalArgumentException("L'immatriculation est obligatoire");
        }
        vehiculeDAO.modifier(vehicule);
    }


    public Vehicule rechercherVehicule(String immatriculation) throws SQLException {

        if(immatriculation == null){
            throw new IllegalArgumentException("Saisir une immatriculation");
        }
        return vehiculeDAO.rechercherParImmatriculation(immatriculation);
    }

}

