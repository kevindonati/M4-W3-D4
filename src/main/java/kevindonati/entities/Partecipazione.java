package kevindonati.entities;

import jakarta.persistence.*;
import kevindonati.entities.Enum.Stato;

@Entity
@Table(name = "Partecipazioni")
public class Partecipazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_partecipazione")
    private long id;

    @ManyToOne
    @JoinColumn(name = "id_persona")
    private Persona persona;

    @ManyToOne
    @JoinColumn(name = "id_evento")
    private Evento evento;

    @Enumerated(EnumType.STRING)
    @Column(name = "stato_partecipazione")
    private Stato stato;

    // COSTRUTTORE VUOTO
    public Partecipazione() {

    }

    // COSTRUTTORE
    public Partecipazione(Persona persona, Evento evento, Stato stato) {
        this.persona = persona;
        this.evento = evento;
        this.stato = stato;
    }

    @Override
    public String toString() {
        return "Partecipazione{" +
                "id=" + id +
                ", id_persona=" + persona +
                ", evento=" + evento +
                ", stato=" + stato +
                '}';
    }
}
