package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Ripley extends AbstractActor implements Movable {
    private Animation normalAnimation;
    private int speed;
    public Ripley(){
        super("Ellen");
        this.normalAnimation=new Animation("sprites/player.png",32,32,0.1f,Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(normalAnimation);
        this.normalAnimation.stop();
        this.speed=2;
    }

    @Override
    public int getSpeed() {
        return this.speed;
    }

    @Override
    public void startedMoving(Direction direction) {
        //Movable.super.startedMoving(direction);
        this.normalAnimation.setRotation(direction.getAngle());
        this.normalAnimation.play();
    }

    @Override
    public void stoppedMoving() {
        //Movable.super.stoppedMoving();
        this.normalAnimation.stop();
    }
}
