package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Growth extends StatusMove{

    public Growth() {
        super(Type.NORMAL, 0, 1);
    }

    @Override protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.SPECIAL_ATTACK, 1);
        p.setMod(Stat.ATTACK, 1);
    }

    @Override public String describe() {
        return "Применяет нормальную способность, повышая свою атаку и специальную атаку";
    }
}
