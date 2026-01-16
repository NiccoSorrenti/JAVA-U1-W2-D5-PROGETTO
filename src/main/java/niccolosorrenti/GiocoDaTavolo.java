package niccolosorrenti;

public class GiocoDaTavolo extends Gioco {

    private int numeroGiocatori;
    private int durataMinuti;

    public GiocoDaTavolo(String id, String titolo, int anno, double prezzo,
                         int numeroGiocatori, int durataMinuti) {

        super(id, titolo, anno, prezzo);

        if (numeroGiocatori < 2 || numeroGiocatori > 10) {
            throw new IllegalArgumentException("Numero giocatori deve essere tra 2 e 10");
        }

        this.numeroGiocatori = numeroGiocatori;
        this.durataMinuti = durataMinuti;
    }

    @Override
    public String toString() {
        return "GiocoDaTavolo {" + super.toString() +
                ", giocatori=" + numeroGiocatori +
                ", durataMinuti=" + durataMinuti +
                '}';
    }
}
