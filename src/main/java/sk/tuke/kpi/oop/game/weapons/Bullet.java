package sk.tuke.kpi.oop.game.weapons;

import sk.tuke.kpi.gamelib.framework.AbstractActor;

public class Bullet extends AbstractActor implements Fireable {
    @Override
    public int getSpeed() {
        return 0;
    }
}
