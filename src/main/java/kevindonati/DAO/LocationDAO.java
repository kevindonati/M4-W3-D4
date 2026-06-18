package kevindonati.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import kevindonati.entities.Location;
import kevindonati.entities.Persona;

public class LocationDAO {
    private final EntityManager entityManager;

    public LocationDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Location location) {
        // CREO TRANSAZIONE
        EntityTransaction transaction = this.entityManager.getTransaction();

        // LA FACCIO PARTIRE
        transaction.begin();

        // PERSIST
        this.entityManager.persist(location);

        // COMMIT
        transaction.commit();

        // CHECK
        System.out.println(location + " salvato nel db");
    }
}
