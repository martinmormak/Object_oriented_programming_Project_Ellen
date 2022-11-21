package sk.tuke.kpi.oop.game.items;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Ammo extends AbstractActor implements Usable<Ripley>{
    public Ammo(){
        Animation normalAnimation;
        normalAnimation=new Animation("sprites/ammo.png",16,16);
        setAnimation(normalAnimation);
    }

    public void controlAmmo() {
        for(Actor actor:getScene().getActors()){
            if(actor instanceof Ripley &&super.intersects(actor)) {
                this.useWith((Ripley) actor);
            }
        }
    }

    @Override
    public void useWith(Ripley ripley) {
        if(ripley.getAmmo()<500) {
            ripley.setAmmo(Math.min(500,ripley.getAmmo()+50));
            getScene().removeActor(this);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::controlAmmo)).scheduleFor(this);
    }
}
