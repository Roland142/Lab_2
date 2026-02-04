package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Focus_Blast extends SpecialMove{

    public Focus_Blast() {
        super(Type.FIGHTING, 120, 0.7);
    }

    @Override public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.1) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    @Override public String describe() {
        return "Применяет Специальный Фокусированный Взрыв";
    }
}
