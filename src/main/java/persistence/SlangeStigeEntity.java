package persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "slange_stige")
public class SlangeStigeEntity {

    @Id
    private int startRute;

    private int sluttRute;

    protected SlangeStigeEntity() {
        //tom konstruktør
    }

    public SlangeStigeEntity(int startRute, int sluttRute) {
        this.startRute = startRute;
        this.sluttRute = sluttRute;
    }

    public int getStartRute() {
        return startRute;
    }

    public int getSluttRute() {
        return sluttRute;
    }

}
