package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.oop.game.Movable;

public class Alien extends AbstractActor implements Movable,Alive,Enemy {
    @Override
    public int getSpeed() {
        return 0;
    }
}
