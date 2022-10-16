package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Controller extends AbstractActor {
    private Animation controllerAnimation;
    private Reactor reactor;

    public Controller(Reactor reactor) {
        this.controllerAnimation = new Animation("sprites/switch.png");
        setAnimation(controllerAnimation);
        this.reactor=reactor;
    }

    public void toggle(){
        if(reactor.isRunning()){
            reactor.turnOff();
        }
        else {
            reactor.turnOn();
        }
    }
}
