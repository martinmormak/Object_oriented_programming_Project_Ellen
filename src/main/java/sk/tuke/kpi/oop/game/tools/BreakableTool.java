package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.framework.AbstractActor;

public abstract class BreakableTool extends AbstractActor {
    private int remainingUses;

    protected  BreakableTool(int remainingUses){
        this.remainingUses=remainingUses;
    }

    public int getNumUses() {
        return this.remainingUses;
    }
    public void use(){
        if(remainingUses<=0)
        {
            return;
        }
        this.remainingUses--;
        if(getNumUses()==0) {
            getScene().removeActor(this);
        }
    }
}
