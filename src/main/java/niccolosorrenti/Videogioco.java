package niccolosorrenti;

public class Videogioco extends Gioco {

    private String piattaforma;
    private int durataOre;
    private Genere genere;

    public Videogioco(String id, String titolo, int anno, double prezzo,
                      String piattaforma, int durataOre, Genere genere) {

        super(id, titolo, anno, prezzo);

        if (durataOre <= 0) {
            throw new IllegalArgumentException("La durata deve essere positiva");
        }

        this.piattaforma = piattaforma;
        this.durataOre = durataOre;
        this.genere = genere;
    }

    @Override
    public String toString() {
        return "Videogioco {" + super.toString() +
                ", piattaforma='" + piattaforma + '\'' +
                ", durataOre=" + durataOre +
                ", genere=" + genere +
                '}';
    }
}
