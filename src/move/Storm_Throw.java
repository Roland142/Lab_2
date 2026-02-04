package move;

import ru.ifmo.se.pokemon.*;

public class Storm_Throw extends PhysicalMove{

    public Storm_Throw() {
        super(Type.FIGHTING, 60, 1);
    }

    @Override
    protected double calcCriticalHit(Pokemon pokemon, Pokemon pokemon1) {
        return (double) 2.0F;
    }

    @Override public String describe() {
        return "Применяет боевую атаку штормовым броском";
    }
}
