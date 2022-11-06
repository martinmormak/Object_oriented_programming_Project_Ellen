package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Reactor;

public class FireExtinguisher extends BreakableTool<Reactor> {
    //private Animation fireExtinguisherAnimation;

    public FireExtinguisher(){
        super(1);
        Animation fireExtinguisherAnimation;
        fireExtinguisherAnimation = new Animation("sprites/extinguisher.png");
        setAnimation(fireExtinguisherAnimation);
    }
    @Override
    public void useWith(Reactor reactor){
        if(reactor==null)return;
        if(reactor.extinguish()){super.useWith(reactor);}
    }
}
