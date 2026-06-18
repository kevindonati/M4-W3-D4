package kevindonati.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import kevindonati.entities.Location;
import kevindonati.entities.Partecipazione;

public class PartecipazioneDAO {
    private final EntityManager entityManager;

    public PartecipazioneDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Partecipazione partecipazione) {
        // CREO TRANSAZIONE
        EntityTransaction transaction = this.entityManager.getTransaction();

        // LA FACCIO PARTIRE
        transaction.begin();

        // PERSIST
        this.entityManager.persist(partecipazione);

        // COMMIT
        transaction.commit();

        // CHECK
        System.out.println(partecipazione + " salvato nel db");
    }
}
