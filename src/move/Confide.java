package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Confide extends StatusMove{

    public Confide() {
        super(Type.NORMAL, 0, 1);
    }

    @Override protected void applyOppEffects(Pokemon p) {
        p.setMod(Stat.SPECIAL_ATTACK, -1);
    }

    @Override public String describe() {
        return "Применяет нормальную способность, понижая специальную атаку выбранного покемона";
    }
}
