package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;

public class ChainBomb extends TimeBomb{
    public ChainBomb(float time) {
        super(time);
    }
    public boolean isInRadius(Actor actor){
        double position=Math.hypot((this.getPosX()+this.getWidth()/2)-actor.getPosX(), (this.getPosY()+this.getHeight()/2)-actor.getPosY());
        position=Math.min(position, Math.hypot((this.getPosX()+this.getWidth()/2)-(actor.getPosX()+actor.getWidth()), (this.getPosY()+this.getHeight()/2)-actor.getPosY()));
        position=Math.min(position, Math.hypot((this.getPosX()+this.getWidth()/2)-actor.getPosX(), (this.getPosY()+this.getHeight()/2)-(actor.getPosY()+actor.getHeight())));
        position=Math.min(position, Math.hypot((this.getPosX()+this.getWidth()/2)-(actor.getPosX()+actor.getWidth()), (this.getPosY()+this.getHeight()/2)-(actor.getPosY()+actor.getHeight())));
        if(position<=50){
            return true;
        }
        return false;
    }

    @Override
    public void detonate() {
        super.detonate();
        for(Actor actor:getScene().getActors()){
            if(actor instanceof ChainBomb&&actor!=this&&isInRadius(actor)&&!((ChainBomb) actor).isActivated()) {
                ((ChainBomb) actor).activate();
            }
        }
    }
}
