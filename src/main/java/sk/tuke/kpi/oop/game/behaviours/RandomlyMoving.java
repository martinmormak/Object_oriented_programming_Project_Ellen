package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

public class RandomlyMoving<M extends Movable> implements Behaviour<M>{
    private Move<Movable> move;
    public void randomMove(M actor){
        new Loop<>(new Invoke<>(this::loopRandomMove)).scheduleFor(actor);
    }
    public void loopRandomMove(M actor){
        Direction direction;
        if(move==null){
            do {
                direction=Direction.values()[(int) (Math.random()*9)];
            }while (direction==Direction.NONE);
            this.move=new Move<>(direction, (float) (Math.random()*5));
            move.scheduleFor(actor);
        }
        if(move.isDone()){
            do {
                direction=Direction.values()[(int) (Math.random()*9)];
            }while (direction==Direction.NONE);
            this.move=new Move<>(Direction.values()[(int) (Math.random()*9)], (float) (Math.random()*5));
            move.scheduleFor(actor);
        }
    }
    @Override
    public void setUp(M actor) {
        if(actor==null)return;
        new Loop<>(new Invoke<>(this::loopRandomMove)).scheduleFor(actor);
    }
}
