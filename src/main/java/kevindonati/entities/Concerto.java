package kevindonati.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import kevindonati.entities.Enum.EventoType;
import kevindonati.entities.Enum.Genere;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("concerto")
public class Concerto extends Evento {
    private Genere genere;
    private boolean inStreaming;

    protected Concerto() {

    }

    public Concerto(String titolo, LocalDate dataEvento, String descrizione, EventoType tipoEvento, int numeroMassimoPartecipanti, Location location, Genere genere, boolean inStreaming) {
        super(titolo, dataEvento, descrizione, tipoEvento, numeroMassimoPartecipanti, location);
        this.genere = genere;
        this.inStreaming = inStreaming;
    }

    @Override
    public String toString() {
        return "Concerto{" +
                super.toString() +
                " genere=" + genere +
                ", inStreaming=" + inStreaming +
                '}';
    }
}
