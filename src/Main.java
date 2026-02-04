import pokemon.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        Pokemon p1 = new Throh("1", 1);
        Pokemon p2 = new Cottonee("2", 1);
        Pokemon p3 = new Whimsicott("3", 1);
        Pokemon p4 = new Bellsprout("4", 1);
        Pokemon p5 = new Weepinbell("5", 1);
        Pokemon p6 = new Victreebel("6", 1);
        b.addAlly(p1);
        b.addAlly(p3);
        b.addAlly(p5);
        b.addFoe(p2);
        b.addFoe(p4);
        b.addFoe(p6);
        b.go();
    }
}
