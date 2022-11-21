package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;

public class Ripley extends AbstractActor implements Movable, Keeper {
    private Animation normalAnimation;
    private int speed;
    private int energy;
    private int ammo;
    private Backpack backpack;
    public Ripley(){
        super("Ellen");
        this.normalAnimation=new Animation("sprites/player.png",32,32,0.1f,Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(normalAnimation);
        this.normalAnimation.stop();
        this.speed=2;
        this.energy=100;
        this.ammo=0;
        this.backpack=new Backpack("Ripley's backpack",10);
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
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

    @Override
    public Backpack getBackpack() {
        return this.backpack;
    }
}
