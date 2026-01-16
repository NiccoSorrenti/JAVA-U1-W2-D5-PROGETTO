package niccolosorrenti;

public abstract class Gioco {

    protected String id;
    protected String titolo;
    protected int annoPubblicazione;
    protected double prezzo;

    public Gioco(String id, String titolo, int annoPubblicazione, double prezzo) {
        if (prezzo <= 0) {
            throw new IllegalArgumentException("Il prezzo deve essere positivo");
        }
        this.id = id;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
    }

    public String getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    @Override
    public String toString() {
        return "ID=" + id +
                ", titolo='" + titolo + '\'' +
                ", anno=" + annoPubblicazione +
                ", prezzo=" + prezzo;
    }
}
