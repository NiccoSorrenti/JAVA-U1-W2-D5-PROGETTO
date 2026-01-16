package niccolosorrenti;

import java.util.ArrayList;
import java.util.List;

public class CollezioneGiochi {

    private List<Gioco> giochi = new ArrayList<>();

    public void aggiungiGioco(Gioco gioco) {
        giochi.add(gioco);
    }

    public void stampaCollezione() {
        giochi.forEach(System.out::println);
    }
}
