package zad2;

public class MovablePoint implements Movable{
    private int x;
    private int y;
    private int xSpeed;
    private int ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException{
        if (y+ySpeed<=MovablesCollection.getMaxY())
            y+=ySpeed;
        else{
            throw new ObjectCanNotBeMovedException(String.format("Point (%d,%d) is out of bounds",x,y+ySpeed));
        }
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException{
        if (y-ySpeed>=0)
            y-=ySpeed;
        else{
            throw new ObjectCanNotBeMovedException(String.format("Point (%d,%d) is out of bounds",x,y-ySpeed));
        }
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException{
        if (x-xSpeed>=0)
            x-=xSpeed;
        else{
            throw new ObjectCanNotBeMovedException(String.format("Point (%d,%d) is out of bounds",x-xSpeed,y));
        }
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException{
        if (x+xSpeed<=MovablesCollection.getMaxX())
            x+=xSpeed;
        else{
            throw new ObjectCanNotBeMovedException(String.format("Point (%d,%d) is out of bounds",x+xSpeed,y));
        }
    }

    @Override
    public int getCurrentXPosition() {
        return x;
    }

    @Override
    public int getCurrentYPosition() {
        return y;
    }

    @Override
    public String toString() {
        return "Movable point with coordinates ("+x+","+y+")"+"\n";
    }

    @Override
    public TYPE getType() {
        return TYPE.POINT;
    }

    //ako trebat

    public int getxSpeed() {
        return xSpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }



}
