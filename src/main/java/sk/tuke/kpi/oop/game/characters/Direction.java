package sk.tuke.kpi.oop.game.characters;

public enum Direction {
    NONE(0,0),
    NORTH(0,1),
    EAST(1,0),
    SOUTH(0,-1),
    WEST(-1,0),
    NORTHEAST(1,1),
    NORTHWEST(-1,1),
    SOUTHEAST(1,-1),
    SOUTHWEST(-1,-1);
    private int dx;
    private int dy;
    Direction(int dx, int dy){
        this.dx=dx;
        this.dy=dy;
    }
    public float getAngle(){
        return (float) (Math.toDegrees(Math.atan2(getDy(), getDx()))-90);
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public Direction combine(Direction other){
        if (this==other)return this;
        for(Direction direction:Direction.values()){
            if(direction.getDy()==this.getDy()+other.getDy()&&direction.getDx()==this.getDx()+other.getDx()){
                return direction;
            }
        }
        return NONE;
    }
}
