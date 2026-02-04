package move;

import ru.ifmo.se.pokemon.*;

public class Body_Slam extends PhysicalMove{

    public Body_Slam() {
        super(Type.NORMAL, 85, 1);
    }

    @Override public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) {
            Effect s = new Effect().condition(Status.PARALYZE).turns(1);
            p.addEffect(s);
        }
    }

    @Override public String describe() {
        return "Применяет нормальную атаку бросаясь на врага всем телом";
    }
}
