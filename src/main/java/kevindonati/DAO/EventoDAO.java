package kevindonati.DAO;

import jakarta.persistence.TypedQuery;
import kevindonati.entities.Concerto;
import kevindonati.entities.Enum.Genere;
import kevindonati.entities.PartitaDiCalcio;
import kevindonati.exceptions.NotFoundExceptions;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import kevindonati.entities.Evento;

import java.util.List;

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

    public List<Concerto> getConcertiInStreaming() {
        TypedQuery<Concerto> query = entityManager.createQuery("SELECT c FROM Concerto c WHERE c.inStreaming = true", Concerto.class);
        return query.getResultList();
    }

    public List<Concerto> getConcertiPerGenere(Genere genere) {
        TypedQuery<Concerto> query = entityManager.createQuery("SELECT c FROM Concerto c WHERE c.genere = :param", Concerto.class);
        query.setParameter("param", genere);
        return query.getResultList();
    }

    public List<PartitaDiCalcio> getPartiteVinteInCasa() {
        TypedQuery<PartitaDiCalcio> query = entityManager.createNamedQuery("getPartiteVinteInCasa", PartitaDiCalcio.class);
        return query.getResultList();
    }

    public List<PartitaDiCalcio> getPartiteVinteInTrasferta() {
        TypedQuery<PartitaDiCalcio> query = entityManager.createNamedQuery("getPartiteVinteInTrasferta", PartitaDiCalcio.class);
        return query.getResultList();
    }


}
