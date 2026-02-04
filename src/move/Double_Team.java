package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Double_Team extends StatusMove{

    public Double_Team() {
        super(Type.NORMAL, 0, 1);
    }

    @Override protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.EVASION, 1);
    }

    @Override public String describe() {
        return "Применяет психическую способность, повышая свое уклонение";
    }
}
