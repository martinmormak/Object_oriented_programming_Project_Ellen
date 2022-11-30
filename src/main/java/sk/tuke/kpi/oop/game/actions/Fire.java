package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.weapons.Bullet;
import sk.tuke.kpi.oop.game.weapons.Fireable;
import sk.tuke.kpi.oop.game.weapons.Firearm;

public class Fire<A extends Armed>implements Action<Armed> {
    private Actor actor;
    private boolean done;
    public Fire(){
        done=false;
    }

    @Override
    public @Nullable Armed getActor() {
        return (Armed) actor;
    }

    @Override
    public void setActor(@Nullable Armed actor) {
        this.actor=actor;
    }

    @Override
    public boolean isDone() {
        return done;
    }

    @Override
    public void execute(float deltaTime) {
        Fireable fireable= getActor().getFirearm().fire();
        if(fireable==null)return;
        getActor().getScene().addActor((Actor) fireable,getActor().getPosX()+getActor().getWidth()/2-fireable.getWidth()/2,getActor().getPosY()+getActor().getHeight()/2-fireable.getHeight()/2);
        new Move<Movable>(Direction.fromAngle(getActor().getAnimation().getRotation()),1000).scheduleFor(fireable);
        done=true;
    }

    @Override
    public void reset() {
        done=false;
    }
}
