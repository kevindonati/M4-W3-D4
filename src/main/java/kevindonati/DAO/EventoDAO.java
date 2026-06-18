package kevindonati.DAO;

import kevindonati.exceptions.NotFoundExceptions;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import kevindonati.entities.Evento;

public class EventoDAO {
    private final EntityManager entityManager;

    public EventoDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Evento nuovoEvento) {
        // CREO TRANSAZIONE
        EntityTransaction transaction = this.entityManager.getTransaction();

        // LA FACCIO PARTIRE
        transaction.begin();

        // PERSIST
        this.entityManager.persist(nuovoEvento);

        // COMMIT
        transaction.commit();

        // CHECK
        System.out.println(nuovoEvento + " salvato nel db");
    }

    public Evento getById(long id) {
        Evento eventoTrovato = this.entityManager.find(Evento.class, id);
        if (eventoTrovato == null) throw new NotFoundExceptions(id);
        return eventoTrovato;
    }

    public void delete(long id) {
        // CREO TRANSAZIONE
        EntityTransaction transaction = this.entityManager.getTransaction();

        // LA FACCIO PARTIRE
        transaction.begin();

        // TROVO OGGETTO DA ELIMINARE
        Evento evDaEliminare = this.getById(id);

        // LO ELIMINO
        this.entityManager.remove(evDaEliminare);

        // COMMIT
        transaction.commit();

        // CHECK
        System.out.println(evDaEliminare + " eliminato con successo dal db");
    }
}
