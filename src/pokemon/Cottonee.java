package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public class Cottonee extends Pokemon {

    public Cottonee(String name, int level) {
        super(name, level);
        setType(Type.FAIRY);
        setStats(40, 27, 60, 37, 50, 66);
        this.addMove(new Dream_Eater());
        this.addMove(new Rest());
        this.addMove(new Double_Team());
    }
}
