package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.GameApplication;
//import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.Backpack;

public class Ripley extends AbstractActor implements Movable, Keeper {
    private Animation normalAnimation;
    private Animation diedAnimation;
    private int speed;
    private int energy;
    private int ammo;
    private Backpack backpack;
    private Disposable movableDisposable;
    private Disposable keeperDisposable;
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("Ripley died", Ripley.class);
    public Ripley(){
        super("Ellen");
        this.normalAnimation=new Animation("sprites/player.png",32,32,0.1f,Animation.PlayMode.LOOP_PINGPONG);
        this.diedAnimation=new Animation("sprites/player_die.png",32,32,0.1f,Animation.PlayMode.ONCE);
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
        if(this.energy>0) {
            this.energy = Math.max(0,energy);
            if (this.energy == 0 && getScene() != null) {
                setAnimation(diedAnimation);
                getScene().getMessageBus().publish(RIPLEY_DIED, this);
                movableDisposable.dispose();
                keeperDisposable.dispose();
            }
        }
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }
    public void showRipleyState(){
        int windowHeight = this.getScene().getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        this.getScene().getGame().getOverlay().drawText(String.valueOf(" || Energy: "+this.getEnergy()+" || Ammo: "+ this.getAmmo()),110,yTextPos);
        this.getScene().getGame().pushActorContainer(this.getBackpack());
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

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        MovableController movableController=new MovableController(this);
        movableDisposable=scene.getInput().registerListener(movableController);
        KeeperController keeperController=new KeeperController(this);
        keeperDisposable=scene.getInput().registerListener(keeperController);
        scene.follow(this);
    }
}
