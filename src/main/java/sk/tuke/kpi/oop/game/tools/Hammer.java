package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends BreakableTool {
    private Animation hammerAnimation;

    public Hammer(){
        this(1);
    }
    public Hammer(int uses){
        super(uses);
        this.hammerAnimation=new Animation("sprites/hammer.png");
        setAnimation(this.hammerAnimation);
    }
}
