package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class PowerSwitch extends AbstractActor {
    private Animation controllerAnimation;
    private Switchable device;

    public PowerSwitch(Switchable switchable) {
        this.controllerAnimation = new Animation("sprites/switch.png");
        setAnimation(controllerAnimation);
        this.device=switchable;
    }

    /*public void toggle(){
        if(reactor.isOn()){
            reactor.turnOff();
        }
        else {
            reactor.turnOn();
        }
    }*/
    public Switchable getDavice()
    {
        return device;
    }
    public void switchOn()
    {
        device.turnOn();
    }
    public void switchOff()
    {
        device.turnOff();
    }
}
