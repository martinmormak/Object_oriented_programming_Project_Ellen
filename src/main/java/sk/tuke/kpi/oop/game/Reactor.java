package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Reactor extends AbstractActor{
    private int temperature;
    private int damage;
    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;

    public Reactor(){
        this.temperature=0;
        this.damage=0;
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(normalAnimation);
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
        if(increment>0) {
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
                    dmg = (int) Math.floor((temperature - 2000) * 0.025);
                    if (dmg > damage) {
                        damage = dmg;
                    }
                    if (damage > 100) {
                        damage = 100;
                    }
                    /*if(damage>=75) {
                        normalAnimation.setFrameDuration(0.025f);
                        hotAnimation.setFrameDuration(0.025f);
                        brokenAnimation.setFrameDuration(0.025f);
                    } else if(damage>=50){
                        normalAnimation.setFrameDuration(0.05f);
                        hotAnimation.setFrameDuration(0.05f);
                        brokenAnimation.setFrameDuration(0.05f);
                    } else if(damage>=25){
                        normalAnimation.setFrameDuration(0.075f);
                        hotAnimation.setFrameDuration(0.075f);
                        brokenAnimation.setFrameDuration(0.075f);
                    }else{
                        normalAnimation.setFrameDuration(0.1f);
                        hotAnimation.setFrameDuration(0.1f);
                        brokenAnimation.setFrameDuration(0.1f);
                    }*/
                }
            }
        }
        updateAnimation();
    }

    public void decreaseTemperature(int decrement){
        if(decrement>0) {
            if (damage < 100) {
                if (damage < 50) {
                    temperature = temperature - decrement;
                } else {
                    temperature = temperature - (decrement / 2);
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
        if(temperature>=6000) {
            setAnimation(brokenAnimation);
        } else if (temperature>4000) {
            setAnimation(hotAnimation);
        } else if (temperature<4000) {
            setAnimation(normalAnimation);
        }
    }
}
