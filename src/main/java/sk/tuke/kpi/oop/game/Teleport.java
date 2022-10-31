package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Teleport extends AbstractActor {
    private Animation normalAnimation;
    private Teleport destination;
    private boolean active;

    public Teleport(){
        this.normalAnimation=new Animation("sprites/lift.png");
        setAnimation(normalAnimation);
        destination=null;
        active =true;
    }

    public Teleport getDestination() {
        return destination;
    }

    public void setDestination(Teleport destination) {

        if(destination!=this){this.destination = destination;}
    }
    public boolean isInRadius(Player player){
        if((player.getPosX()+player.getWidth()/2)>this.getPosX()&&(player.getPosY()+player.getHeight()/2)>this.getPosY()&&
            (player.getPosX()+player.getWidth()/2)<this.getPosX()+this.getWidth()&&(player.getPosY()+player.getHeight()/2)<this.getPosY()+this.getHeight()){
            return true;
        }
        this.setActive(true);
        return false;
    }

    /*public boolean isInDestination(Player player){
        if((player.getPosX()+player.getWidth()/2)>destination.getPosX()&&(player.getPosY()+player.getHeight()/2)>destination.getPosY()&&
            (player.getPosX()+player.getWidth()/2)<destination.getPosX()+destination.getWidth()&&(player.getPosY()+player.getHeight()/2)<destination.getPosY()+destination.getHeight()){
            return true;
        }
        return false;
    }*/
    public void setActive(boolean active){
        this.active=active;
    }
    public void controlTeleport() {
        for(Actor actor:getScene().getActors()){
            if(actor instanceof Player&&isInRadius((Player) actor))
            {
                teleportPlayer((Player) actor);
            }
        }
    }

    public void teleportPlayer(Player player) {
        if(isInRadius(player)&&this.destination!=null&&this.active)
        {
            this.destination.setActive(false);
            player.setPosition((this.destination.getPosX()+this.destination.getWidth()/2)-player.getWidth()/2,(this.destination.getPosY()+this.destination.getHeight()/2)-player.getHeight()/2);
            /*while (this.isInDestination(player)) {
            }
            this.destination.setActive(true);*/
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new  Loop<>(new Invoke<>(this::controlTeleport)).scheduleFor(this);
    }
}
