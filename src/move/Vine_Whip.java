package move;

import ru.ifmo.se.pokemon.*;

public class Vine_Whip extends PhysicalMove{

    public Vine_Whip() {
        super(Type.GRASS, 45, 1);
    }

    @Override public String describe() {
        return "Применяет каменную атаку вызывая оползень";
    }
}
