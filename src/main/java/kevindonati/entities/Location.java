package kevindonati.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private long id;

    @Column(name = "nome_location", nullable = false)
    private String nome;

    @Column(name = "citta_location", nullable = false)
    private String citta;

    @OneToMany(mappedBy = "location")
    private List<Evento> eventi;

    // COSTRUTTORE VUOTO
    public Location() {

    }

    // COSTRUTTORE
    public Location(String nome, String citta) {
        this.nome = nome;
        this.citta = citta;
    }

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", citta='" + citta + '\'' +
                '}';
    }
}
