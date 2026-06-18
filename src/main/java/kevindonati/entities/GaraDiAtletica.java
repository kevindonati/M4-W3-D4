package kevindonati.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.Set;

@Entity
@DiscriminatorValue("gara_atletica")
public class GaraDiAtletica extends Evento {
    @ManyToMany
    private Set<Persona> atleti;
    @ManyToOne
    private Persona vincitore;

    protected GaraDiAtletica() {

    }

    public GaraDiAtletica(Set<Persona> atleti, Persona vincitore) {
        this.atleti = atleti;
        this.vincitore = vincitore;
    }

    @Override
    public String toString() {
        return "GaraDiAtletica{" +
                "atleti=" + atleti +
                ", vincitore=" + vincitore +
                '}';
    }
}
