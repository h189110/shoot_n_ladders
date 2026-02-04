package persistence;

import jakarta.persistence.EntityManager;
import java.util.Optional;

public class SlangeStigeRepository {

    private final EntityManager em;

    public SlangeStigeRepository(EntityManager em) {
        this.em = em;
    }

    /**
     * Returnerer slutt-rute hvis ruten er start på slange/stige.
     * Hvis ikke: Optional.empty()
     */
    public Optional<Integer> finnDestinasjon(int ruteNr) {
        SlangeStigeEntity entity =
                em.find(SlangeStigeEntity.class, ruteNr);

        if (entity == null) {
            return Optional.empty();
        }
        return Optional.of(entity.getSluttRute());
    }

}
