package sk.tuke.kpi.oop.game.weapons;
public abstract class Firearm {
    private int maximumShots;
    private int initialShots;

    protected  Firearm(int maximumShots, int initialShots){
        this.maximumShots=maximumShots;
        this.initialShots=initialShots;
    }
    protected  Firearm(int maximumShots){
        this(maximumShots,maximumShots);
    }

    public int getMaximumShots() {
        return maximumShots;
    }

    public int getInitialShots() {
        return initialShots;
    }
}
