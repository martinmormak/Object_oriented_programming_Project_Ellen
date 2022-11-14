package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Direction;
import sk.tuke.kpi.oop.game.characters.Movable;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.MovableController;

import java.rmi.MarshalledObject;

public class FirstSteps implements SceneListener {
    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Ripley ripley=new Ripley();
        scene.addActor(ripley,0,0);
        /*Move move=new Move(Direction.SOUTH,2);
        move.setActor(ripley);
        move.execute(1);*/
        MovableController movableController=new MovableController(ripley);
        scene.getInput().registerListener(movableController);
    }
}
