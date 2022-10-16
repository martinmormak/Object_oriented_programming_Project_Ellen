package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends AbstractActor {
    private Animation hammerAnimation;
    private int numUses;

    public Hammer(){
        this.hammerAnimation=new Animation("sprites/hammer.png");
        setAnimation(this.hammerAnimation);
        this.numUses = 1;
    }

    public int getNumUses() {
        return this.numUses;
    }

    public void use(){
        this.numUses--;
        getScene().removeActor(this);
    }
}
