package kevindonati;

import kevindonati.DAO.EventoDAO;
import kevindonati.DAO.LocationDAO;
import kevindonati.DAO.PartecipazioneDAO;
import kevindonati.DAO.PersonaDAO;
import kevindonati.entities.*;
import kevindonati.entities.Enum.EventoType;
import kevindonati.entities.Enum.Genere;
import kevindonati.entities.Enum.Sesso;
import kevindonati.entities.Enum.Stato;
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
        Location campNou = new Location("Stadio Camp Nou", "Barcellona");
        Location parcoDeiPrincipi = new Location("Stadio Parco dei Principi", "Parigi");

        Persona p1 = new Persona("Marco", "Rossi", "Marcorossi@gmail.com", LocalDate.of(1978, 5, 15), Sesso.M);
        Persona p2 = new Persona("Laura", "Rossi", "Laurarossi@gmail.com", LocalDate.of(1975, 1, 27), Sesso.F);
        Persona p3 = new Persona("Carmelo", "Verdi", "CarmeloVerdi@gmail.com", LocalDate.of(1985, 11, 2), Sesso.M);

//        Evento ev1 = new Evento("Concerto", LocalDate.of(2027, 4, 6), "Concerto Marracash Sansiro", EventoType.PUBBLICO, 200000, sanSiro);
//        Evento ev2 = new Evento("Mercato usato", LocalDate.of(2026, 8, 6), "Mercatino dell'usato Genova Piazza Principe", EventoType.PUBBLICO, 120000, genova);
//        Evento ev3 = new Evento("Party yacht Monaco", LocalDate.of(2026, 8, 15), "Luxury party sullo yacht a Monaco", EventoType.PRIVATO, 300, monaco);

        Concerto c1 = new Concerto("Marra", LocalDate.of(2027, 4, 6), "Concerto Marracash Sansiro", EventoType.PUBBLICO, 200000, sanSiro, Genere.POP, true);
        Concerto c2 = new Concerto("Sfera", LocalDate.of(2026, 10, 8), "Concerto Sfera Monaco", EventoType.PUBBLICO, 10000, monaco, Genere.POP, false);
        Concerto c3 = new Concerto("Nitro", LocalDate.of(2028, 7, 18), "Concerto Nitro Sansiro", EventoType.PUBBLICO, 200000, sanSiro, Genere.ROCK, true);
        Concerto c4 = new Concerto("Drake", LocalDate.of(2027, 8, 15), "Concerto Drake Monaco", EventoType.PRIVATO, 1000, monaco, Genere.POP, false);

        PartitaDiCalcio BarReal = new PartitaDiCalcio("Barcellona - Real Marid", LocalDate.of(2026, 9, 15), "El clasico", EventoType.PUBBLICO, 105000, campNou, "Barcellona", "Real Madrid", "Barcellona", 4, 2);
        PartitaDiCalcio PsgMonaco = new PartitaDiCalcio("Psg - Monaco", LocalDate.of(2026, 10, 15), "Sfida per il primo posto del campionato francese", EventoType.PUBBLICO, 125000, parcoDeiPrincipi, "Psg", "Monaco", "Psg", 4, 3);

        Partecipazione partecipazione1 = new Partecipazione(p1, c1, Stato.DA_CONFERMARE);
        Partecipazione partecipazione2 = new Partecipazione(p2, c2, Stato.CONFERMATA);
        Partecipazione partecipazione3 = new Partecipazione(p3, c4, Stato.CONFERMATA);

//        locationDAO.save(monaco);
//        locationDAO.save(campNou);
//        locationDAO.save(parcoDeiPrincipi);
//
//        personaDAO.save(p1);
//        personaDAO.save(p2);
//        personaDAO.save(p3);
//
//        eventoDAO.save(BarReal);
//        eventoDAO.save(PsgMonaco);
//        eventoDAO.save(c3);
//        eventoDAO.save(c4);
//
//        partecipazioneDAO.save(partecipazione1);
//        partecipazioneDAO.save(partecipazione2);
//        partecipazioneDAO.save(partecipazione3);

        eventoDAO.getConcertiInStreaming().forEach(System.out::println);
        eventoDAO.getConcertiPerGenere(Genere.ROCK).forEach(System.out::println);
        eventoDAO.getPartiteVinteInTrasferta().forEach(System.out::println);
    }

}
