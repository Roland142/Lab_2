package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Swagger extends StatusMove{

    public Swagger() {
        super(Type.NORMAL, 0, 0.85);
    }

    @Override protected void applyOppEffects(Pokemon p) {
        p.setMod(Stat.ATTACK, 2);
        p.confuse();
    }

    @Override public String describe() {
        return "Применяет нормальную способность, повышая атаку выбранного покемона и накладывая на него растерянность";
    }
}
