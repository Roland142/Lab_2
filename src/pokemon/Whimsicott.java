package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public final class Whimsicott extends Cottonee {

    public Whimsicott(String name, int level) {
        super(name, level);
        setStats(60, 67, 85, 77, 75, 116);
        this.addMove(new Hurricane());
    }
}
