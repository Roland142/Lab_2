package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public class Bellsprout extends Pokemon {

    public Bellsprout(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(50, 75, 35, 70, 30, 40);
        this.addMove(new Swagger());
        this.addMove(new Confide());
    }
}
