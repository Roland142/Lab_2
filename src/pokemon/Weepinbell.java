package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public class Weepinbell extends Bellsprout {

    public Weepinbell(String name, int level) {
        super(name, level);
        setStats(65, 90, 50, 85, 45, 55);
        this.addMove(new Growth());
    }
}
