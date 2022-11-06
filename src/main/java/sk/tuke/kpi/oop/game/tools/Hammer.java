package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Reactor;

public class Hammer extends BreakableTool<Reactor> {
    //private Animation hammerAnimation;

    public Hammer(){
        this(1);
    }
    public Hammer(int uses){
        super(uses);
        Animation hammerAnimation;
        hammerAnimation=new Animation("sprites/hammer.png");
        setAnimation(hammerAnimation);
    }
    @Override
    public void useWith(Reactor reactor){
        if(reactor==null)return;
        if(reactor.repair()){super.useWith(reactor);}
    }
}
