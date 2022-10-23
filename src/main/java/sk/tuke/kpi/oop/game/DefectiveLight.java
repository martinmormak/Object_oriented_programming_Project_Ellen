package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

public class DefectiveLight extends Light{
    private int randomNumber;

    public DefectiveLight(){super();}
    public void randRandomNumber()
    {
        this.randomNumber=(int)(Math.random()*(21));
        if(randomNumber==1){
            toggle();
        }
    }
    @Override
    public void addedToScene(@NotNull Scene scene){
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::randRandomNumber)).scheduleFor(this);
    }
}
