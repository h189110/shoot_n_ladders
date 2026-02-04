package domain;

import java.util.List;

public class Spill {
    private List<Spiller> spillere;
    private Brett brett;
    private Terning terning;
    private int aktivSpillerIndex;

    public void spillTur() {
        Spiller spiller = spillere.get(aktivSpillerIndex);
        int kast = terning.kast();

        if(spiller.getBrikke().getPosisjon() + kast<=100){
            spiller.getBrikke().flytt(kast);

            int nyPos = brett.sjekkSlangeEllerStige(spiller.getBrikke().getPosisjon());


        }

        if ( spiller.getBrikke().getPosisjon() == 100){
            System.out.println(spiller.getNavn() + "Winner");
        }

        aktivSpillerIndex = (aktivSpillerIndex + 1) % spillere.size();

    }
}
