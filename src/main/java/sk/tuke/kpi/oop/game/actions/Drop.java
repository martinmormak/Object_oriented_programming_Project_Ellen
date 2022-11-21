package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Drop extends AbstractAction<Keeper> {
    @Override
    public void execute(float deltaTime) {
        if(getActor()!=null) {
            if(getActor().getBackpack().getSize()>0) {
                getActor().getScene().addActor(getActor().getBackpack().peek(), getActor().getPosX() + getActor().getWidth() / 2 - getActor().getBackpack().peek().getWidth() / 2, getActor().getPosY() + getActor().getHeight() / 2 - getActor().getBackpack().peek().getHeight() / 2);
                getActor().getBackpack().remove(getActor().getBackpack().peek());
            }
        }
    }
}
