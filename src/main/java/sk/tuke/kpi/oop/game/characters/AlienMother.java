package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;

public class AlienMother extends Alien {
    public AlienMother(){
        super(200);
        Animation normalAnimation=new Animation("sprites/mother.png",112,162,0.2f, Animation.PlayMode.LOOP);
        setAnimation(normalAnimation);
    }
}
