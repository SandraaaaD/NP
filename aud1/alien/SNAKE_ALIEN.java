package alien;

public class SNAKE_ALIEN extends Alien{
    public SNAKE_ALIEN(int type, int health, String name) {
        super(type, health, name);
    }

    @Override
    public double getDamage() {
        return 10;
    }
}
