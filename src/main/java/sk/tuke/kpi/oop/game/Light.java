package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor {
    private Animation onLightAnimation;
    private Animation offLightAnimation;
    private boolean sw;
    private boolean connected;

    public Light() {
        this.onLightAnimation = new Animation("sprites/light_on.png");
        this.offLightAnimation = new Animation("sprites/light_off.png");
        setAnimation(offLightAnimation);
        sw=false;
        connected=false;
    }

    public void setElectricityFlow(boolean connected){
        this.connected=connected;
        if(this.connected==false){
            setAnimation(offLightAnimation);
        } else if (sw==true) {
            setAnimation(onLightAnimation);
        }
    }

    public void toggle(){
        if(sw==true)
        {
            sw=false;
        } else if (sw==false)
        {
            sw=true;
        }
        if(sw==true&&connected==true) {
            setAnimation(onLightAnimation);
        }else {
            setAnimation(offLightAnimation);
        }
    }
}
