package domain;

import persistence.SlangeStigeRepository;

import java.util.List;

public class Brett {
    private static final int MAKS_RUTER = 100;
    private List<Rute> ruter;
    private SlangeStigeRepository repo;

    public int sjekkSlangeEllerStige(int rutenr){
        return repo.finnDestinasjon(rutenr).orElse(rutenr);
    }
}
