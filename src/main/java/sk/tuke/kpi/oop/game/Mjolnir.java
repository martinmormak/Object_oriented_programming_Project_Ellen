package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.graphics.Animation;

public class Mjolnir extends Hammer{

    private Animation mjolnirAnimation;
    private int numUses;

    public Mjolnir()
    {
        this.mjolnirAnimation=new Animation("sprites/hammer.png");
        setAnimation(this.mjolnirAnimation);
        this.numUses=4;
    }
    public void use(){
        this.numUses--;
        if(numUses==0) {
            getScene().removeActor(this);
        }
    }
}
