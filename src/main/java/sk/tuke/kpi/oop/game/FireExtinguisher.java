package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class FireExtinguisher extends AbstractActor {

    private Animation fireExtinguisherAnimation;
    private int numUses;
    public FireExtinguisher(){
        fireExtinguisherAnimation = new Animation("sprites/extinguisher.png");
        setAnimation(fireExtinguisherAnimation);
        numUses=1;
    }

    public void use(){
        this.numUses--;
        getScene().removeActor(this);
    }
}
