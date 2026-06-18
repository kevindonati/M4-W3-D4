package kevindonati;

import kevindonati.DAO.EventoDAO;
import kevindonati.DAO.LocationDAO;
import kevindonati.DAO.PartecipazioneDAO;
import kevindonati.DAO.PersonaDAO;
import kevindonati.entities.*;
import kevindonati.exceptions.NotFoundExceptions;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("gestioneeventi");

    public static void main(String[] args) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        LocationDAO locationDAO = new LocationDAO(entityManager);
        PersonaDAO personaDAO = new PersonaDAO(entityManager);
        EventoDAO eventoDAO = new EventoDAO(entityManager);
        PartecipazioneDAO partecipazioneDAO = new PartecipazioneDAO(entityManager);


        Location monaco = new Location("Yacht Club", "Monaco");
        Location sanSiro = new Location("Stadio San Siro", "Milano");
        Location genova = new Location("Piazza Principe", "Genova");

        Persona p1 = new Persona("Marco", "Rossi", "Marcorossi@gmail.com", LocalDate.of(1978, 5, 15), Sesso.M);
        Persona p2 = new Persona("Laura", "Rossi", "Laurarossi@gmail.com", LocalDate.of(1975, 1, 27), Sesso.F);
        Persona p3 = new Persona("Carmelo", "Verdi", "CarmeloVerdi@gmail.com", LocalDate.of(1985, 11, 2), Sesso.M);

        Evento ev1 = new Evento("Concerto", LocalDate.of(2027, 4, 6), "Concerto Marracash Sansiro", EventoType.PUBBLICO, 200000, sanSiro);
        Evento ev2 = new Evento("Mercato usato", LocalDate.of(2026, 8, 6), "Mercatino dell'usato Genova Piazza Principe", EventoType.PUBBLICO, 120000, genova);
        Evento ev3 = new Evento("Party yacht Monaco", LocalDate.of(2026, 8, 15), "Luxury party sullo yacht a Monaco", EventoType.PRIVATO, 300, monaco);

        Partecipazione partecipazione1 = new Partecipazione(p1, ev1, Stato.DA_CONFERMARE);
        Partecipazione partecipazione2 = new Partecipazione(p2, ev3, Stato.CONFERMATA);
        Partecipazione partecipazione3 = new Partecipazione(p3, ev2, Stato.CONFERMATA);

        locationDAO.save(monaco);
        locationDAO.save(sanSiro);
        locationDAO.save(genova);

        personaDAO.save(p1);
        personaDAO.save(p2);
        personaDAO.save(p3);

        eventoDAO.save(ev1);
        eventoDAO.save(ev2);
        eventoDAO.save(ev3);

        partecipazioneDAO.save(partecipazione1);
        partecipazioneDAO.save(partecipazione2);
        partecipazioneDAO.save(partecipazione3);
    }

}
