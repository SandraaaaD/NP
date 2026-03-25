package alien;

public class OGRE_ALIEN extends Alien{
    public OGRE_ALIEN(int type, int health, String name) {
        super(type, health, name);
    }

    @Override
    public double getDamage() {
        return 6;
    }
}
