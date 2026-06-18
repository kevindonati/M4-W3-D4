package kevindonati.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import kevindonati.entities.Persona;

public class PersonaDAO {
    private final EntityManager entityManager;

    public PersonaDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Persona nuovaPersona) {
        // CREO TRANSAZIONE
        EntityTransaction transaction = this.entityManager.getTransaction();

        // LA FACCIO PARTIRE
        transaction.begin();

        // PERSIST
        this.entityManager.persist(nuovaPersona);

        // COMMIT
        transaction.commit();

        // CHECK
        System.out.println(nuovaPersona + " salvato nel db");
    }
}
