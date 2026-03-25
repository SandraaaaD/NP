package zad2;

public class MovableCircle implements Movable{
    private int radius;
    private MovablePoint centar;

    public MovableCircle(int radius, MovablePoint centar) {
        this.radius = radius;
        this.centar = centar;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException{
        centar.moveUp();

    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException{
        centar.moveDown();

    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException{
        centar.moveLeft();

    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException{

        centar.moveRight();

    }

    @Override
    public int getCurrentXPosition() {
        return centar.getCurrentXPosition();
    }

    @Override
    public int getCurrentYPosition() {
        return centar.getCurrentYPosition();
    }

    @Override
    public TYPE getType() {
        return TYPE.CIRCLE;
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return "Movable circle with center coordinates ("+getCurrentXPosition()+","+getCurrentYPosition()+") and radius "+radius+"\n";
    }


}
