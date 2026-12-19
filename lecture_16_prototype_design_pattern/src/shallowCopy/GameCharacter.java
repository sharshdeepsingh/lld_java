package shallowCopy;

public class GameCharacter implements Prototype<GameCharacter>{


    private String type;
    private int health;
    private int damage;
    private int speed;

    public GameCharacter(String type, int health, int damage, int speed) {
        this.type = type;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
    }

    private GameCharacter(GameCharacter original){
        this.type=original.type;
        this.damage=original.damage;
        this.speed=original.speed;
        this.health=original.health;
    }

    public void setHealth(int health){
        this.health=health;
    }

    @Override
    public GameCharacter copy() {
       return new GameCharacter(this);
    }


    @Override
    public String toString() {
        return "GameCharacter{" +
                "type='" + type + '\'' +
                ", health=" + health +
                ", damage=" + damage +
                ", speed=" + speed +
                '}';
    }
}
