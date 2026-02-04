package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public final class Throh extends Pokemon {

    public Throh(String name, int level) {
        super(name, level);
        setType(Type.FIGHTING);
        setStats(120, 100, 85, 30, 85, 45);
        this.addMove(new Focus_Blast());
        this.addMove(new Body_Slam());
        this.addMove(new Rock_Slide());
        this.addMove(new Storm_Throw());
    }
}
