package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;
import sk.tuke.kpi.oop.game.tools.FireExtinguisher;
import sk.tuke.kpi.oop.game.tools.Hammer;

public class Reactor extends AbstractActor{
    private int temperature;
    private int damage;
    private boolean status;
    private Animation offAnimation;
    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation extinguishedAnimation;
    private Light light;

    public Reactor(){
        this.temperature=0;
        this.damage=0;
        this.status=false;
        this.offAnimation = new Animation("sprites/reactor.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.extinguishedAnimation = new Animation("sprites/reactor_extinguished.png");
        setAnimation(normalAnimation);
        light=null;
    }

    public int getDamage() {
        return damage;
    }

    public int getTemperature() {
        return temperature;
    }

    public void increaseTemperature(int increment){
        int inc=increment;
        int dmg;
        if(increment>0 && status==true) {
            if (damage > 66) {
                inc = 2 * increment;
            } else if (damage >= 33) {
                inc = (int) Math.ceil(increment + increment / 2);
            }
            temperature = temperature + inc;
            if (temperature < 0) {
                temperature = 0;
            }
            if (temperature > 2000) {
                if (inc > 0) {
                    dmg = (int) Math.ceil((temperature - 2000) * 0.025);
                    if (dmg > damage) {
                        damage = dmg;
                    }
                    if (damage >= 100) {
                        damage = 100;
                        turnOff();
                    }
                }
            }
        }
        updateAnimation();
    }

    public void decreaseTemperature(int decrement){
        if(decrement > 0 && status==true) {
            if (damage < 100) {
                if (damage < 50) {
                    temperature = temperature - decrement;
                } else {
                    temperature = (int) Math.ceil(temperature - (decrement / 2));
                }
                if (temperature < 0) {
                    temperature = 0;
                }
            }
        }
        updateAnimation();
    }

    private void updateAnimation()
    {
        if(temperature >= 6000){
            setAnimation(brokenAnimation);
        }else if (temperature > 4000) {
            setAnimation(hotAnimation);
        } else if (temperature < 4000) {
            setAnimation(normalAnimation);
        }
        if(status==false) {
            setAnimation(offAnimation);
        }
        if(temperature <6000 && damage==100){
            setAnimation(extinguishedAnimation);
        }
        if(damage>=75) {
            getAnimation().setFrameDuration(0.025f);
        } else if(damage>=50){
            getAnimation().setFrameDuration(0.05f);
        } else if(damage>=25){
            getAnimation().setFrameDuration(0.075f);
        }else{
            getAnimation().setFrameDuration(0.1f);
        }
    }

    public void repairWith(Hammer hammer)
    {
        if(hammer == null || this.damage == 100)
        {
            return;
        }

        damage=Math.max(0,damage-50);
        temperature = (int)Math.max(2000,2000+damage*40);
        updateAnimation();
        hammer.use();
    }

    public void turnOn(){
        status=true;
        updateAnimation();
        if(this.light!=null) {
            this.light.setElectricityFlow(true);
        }
    }

    public void turnOff(){
        status=false;
        updateAnimation();
        if(this.light!=null) {
            this.light.setElectricityFlow(false);
        }
    }
    public boolean isRunning(){
        return status;
    }
    public void addLight(Light light){
        if(this.light!=null) {
            return;
        }
        this.light=light;
        if(this.status==true&&this.getDamage()<100) {
            this.light.setElectricityFlow(true);
        } else {
            this.light.setElectricityFlow(false);
        }
    }

    public void removeLight(){
        this.light.setElectricityFlow(false);
        this.light=null;
    }

    public void extinguishWith(FireExtinguisher fireExtinguisher){
        if(this.damage==100){
            fireExtinguisher.use();
            this.temperature=4000;
            updateAnimation();
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }
}
