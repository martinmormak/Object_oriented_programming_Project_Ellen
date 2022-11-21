package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;

import java.util.ArrayList;
import java.util.List;

public class KeeperController implements KeyboardListener {
    private Keeper keeper;
    private List<Input.Key> action=new ArrayList<>(){{
        add(Input.Key.ENTER);
        add(Input.Key.BACKSPACE);
        add(Input.Key.S);
    };};

    public KeeperController(Keeper keeper) {
        this.keeper=keeper;
    }

    @Override
    public void keyPressed(Input.@NotNull Key key) {
        KeyboardListener.super.keyPressed(key);
        if(action.contains(key)){
            switch (key){
                case ENTER:{
                    Take take=new Take();
                    take.setActor(keeper);
                    take.execute(0);
                    break;
                }
                case BACKSPACE:{
                    Drop drop=new Drop();
                    drop.setActor(keeper);
                    drop.execute(0);
                    break;
                }
                case S:{
                    Shift shift=new Shift();
                    shift.setActor(keeper);
                    shift.execute(0);
                    break;
                }
            }
        }
    }
}
