package alien;

public class MARSHMALLOW_MAN_ALIEN extends Alien{
    public MARSHMALLOW_MAN_ALIEN(int type, int health, String name) {
        super(type, health, name);
    }

    @Override
    public double getDamage() {
        return 1;
    }
}
