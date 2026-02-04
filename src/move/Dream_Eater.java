package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Dream_Eater extends SpecialMove{

    public Dream_Eater() {
        super(Type.PSYCHIC, 100, 1);
    }

    @Override public void applyOppDamage(Pokemon p, double damage) {
        if (p.getCondition() == Status.SLEEP) {
            p.setMod(Stat.HP, (int) power);
        }
    }

    @Override public void applySelfDamage(Pokemon p, double damage) {
        if (p instanceof Whimsicott) {
            p.setMod(Stat.HP, (int) -(60-p.getHP()));
        } else if (p instanceof Cottonee) {
            p.setMod(Stat.HP, (int) -(40-p.getHP()));
        }
    }

    @Override public String describe() {
        return "Применяет специальную психическую атаку, пожирая сны противника";
    }
}
