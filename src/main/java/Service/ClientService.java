package Service;

import model.Client;
import dao.ClientDAO;
import java.sql.SQLException;
import java.util.List;

public class ClientService {

    private final ClientDAO clientDAO;

    public ClientService(ClientDAO clientDAO){
        this.clientDAO = clientDAO;
    }

    public void ajouterClient(Client client) throws SQLException {

        if(client == null){
            throw new IllegalArgumentException("Le client est obligatoire");
        }

        if (client.getNom() == null || client.getNom().isBlank()){
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if(client.getPrenom() == null || client.getPrenom().isBlank()){
            throw new IllegalArgumentException("Le prenom est obligatoire");
        }

        clientDAO.ajouter(client);
    }


    public List<Client> obtenirClients() throws SQLException {
        return clientDAO.rechercherTous();
    }


    public Client rechercherClient(String nom) throws SQLException {

        if(nom == null){
            throw new IllegalArgumentException("saisir un nom");
        }

        return clientDAO.rechercherParNom(nom);
    }


    public void modifierClient(Client client) throws SQLException{

        if(client == null || client.getId()<=0){
            throw new IllegalArgumentException("Client invalide");
        }

        if (client.getNom() == null || client.getNom().isBlank()){
            throw new IllegalArgumentException("Le nom est obligattoire");
        }

        if (client.getPrenom() == null || client.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prenom est obligatoire");
        }

        clientDAO.modifier(client);
    }


    public void desactiverCLient(int id) throws SQLException {

        if(id<=0){
            throw new IllegalArgumentException("Identifiant invalide");
        }

        clientDAO.desactiver(id);
    }

}
