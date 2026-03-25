package zad2;

import java.util.Arrays;

public class MovablesCollection {
    private Movable [] movable;
    private int brMovable;
    private int maxNiza;
    private static int maxX;
    private static int maxY;

    public MovablesCollection(int maxX, int maxY) {
        MovablesCollection.maxX = maxX;
        MovablesCollection.maxY = maxY;
        this.brMovable = 0;
        this.maxNiza=10;
        movable = new Movable[maxNiza];

    }

    public boolean pomestvanje_tochka(MovablePoint point){
        if (point.getCurrentXPosition()>0 && point.getCurrentXPosition()<maxX &&
                point.getCurrentYPosition()>0 && point.getCurrentYPosition()<maxY){
            return true;
        }
        return false;
    }

    public boolean pomestvanje_krug(MovableCircle circle){
        if (circle.getCurrentXPosition()-circle.getRadius()>=0 &&
                circle.getCurrentXPosition()+circle.getRadius()<=maxX &&
                circle.getCurrentYPosition()-circle.getRadius()>=0 &&
                circle.getCurrentYPosition()+circle.getRadius()<=maxY){
            return true;
        }
        return false;
    }



    public void addMovableObject(Movable m) throws MovableObjectNotFittableException{
        if(m instanceof MovablePoint){
            if (!pomestvanje_tochka((MovablePoint) m)){
                throw new MovableObjectNotFittableException(String.format("Movable circle with center (%d,%d) can not be fitted into the collection",m.getCurrentXPosition(),m.getCurrentYPosition()));
            }

        }

        if(m instanceof MovableCircle){
            if (!pomestvanje_krug((MovableCircle) m)){
                throw new MovableObjectNotFittableException(String.format("Movable circle with center (%d,%d) and radius %d can not be fitted into the collection",m.getCurrentXPosition(),m.getCurrentYPosition(),((MovableCircle) m).getRadius()));
            }

        }

        if (brMovable == maxNiza) {
            movable= Arrays.copyOf(movable,maxNiza*2);
            maxNiza*=2;
        }

        movable[brMovable++]=m;

    }

    void moveObjectsFromTypeWithDirection (TYPE type, DIRECTION direction){
        for (Movable m : movable){
            if (m!=null && m.getType()==type){
                try {
                    if (direction==DIRECTION.UP){
                        m.moveUp();
                    }
                    else if (direction==DIRECTION.DOWN){
                        m.moveDown();
                    }
                    else if (direction==DIRECTION.LEFT){
                        m.moveLeft();
                    }
                    else if (direction==DIRECTION.RIGHT){
                        m.moveRight();
                    }
                }

                catch (Exception e){
                    System.out.println(e.getMessage());
                }

            }
        }
    }

    @Override
    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Collection of movable objects with size"+brMovable+":"+"\n");
//        for (Movable m : movable){
//            sb.append(m.toString()+"\n");
//        }
//
//        return sb.toString();

        StringBuilder sb = new StringBuilder();
        sb.append("Collection of movable objects with size ")
                .append(brMovable)
                .append(":\n");

        for (Movable m : movable) {
            if (m!=null){
                sb.append(m.toString())
                        .append("\n");
            }

        }

        return sb.toString();
    }

    public Movable[] getMovable() {
        return movable;
    }

    public static int getMaxX() {
        return maxX;
    }

    public static int getMaxY() {
        return maxY;
    }

    public static void setxMax(int maxX) {
        MovablesCollection.maxX = maxX;
    }

    public static void setyMax(int maxY) {
        MovablesCollection.maxY = maxY;
    }
}
