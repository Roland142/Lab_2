package move;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Rest extends StatusMove{

    public Rest() {
        super(Type.PSYCHIC, 0, 1);
    }

    @Override protected void applySelfEffects(Pokemon p) {
        if (p.getCondition() != Status.SLEEP) {
            Effect s = new Effect().condition(Status.SLEEP).turns(2);
            p.setCondition(s);
        }
    }

    // Пользователь засыпает и мгновенно восстанавливает все свои HP. Если у пользователя есть другой важный статусный эффект, сон заменит его. Пользователь всегда просыпается через два хода или через один ход с Ранней Пташкой.
    //Эта атака не срабатывает, если покемон не может заснуть из-за Шумного состояния, Бессонницы или Жизненного Духа. Она также не срабатывает, если покемон полностью здоров или уже спит.

    @Override public String describe() {
        return "Применяет психическую способность, засыпая и восстонавливая себе здоровье";
    }
}
