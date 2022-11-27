package sk.tuke.kpi.oop.game.weapons;

public class Gun extends Firearm{
    protected Gun(int maximumShots, int initialShots) {
        super(maximumShots, initialShots);
    }

    protected Gun(int maximumShots) {
        super(maximumShots);
    }
}
