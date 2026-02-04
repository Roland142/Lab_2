package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Hurricane extends SpecialMove{

    public Hurricane() {
        super(Type.FLYING, 110, 0.7);
    }

    @Override public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) {
            p.confuse();
        }
    }

    @Override public String describe() {
        return "Применяет специальную атаку, запуская во врага ураган";
    }
}
