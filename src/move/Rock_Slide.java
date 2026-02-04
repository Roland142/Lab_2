package move;

import ru.ifmo.se.pokemon.*;

public class Rock_Slide extends PhysicalMove{

    public Rock_Slide() {
        super(Type.ROCK, 75, 0.9);
    }

    @Override public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) {
            Effect.flinch(p);
        }
    }

    @Override public String describe() {
        return "Применяет каменную атаку вызывая оползень";
    }
}
