package deepCopy;

public class GameCharacter implements Prototype<GameCharacter> {


    private String type;
    private int health;
    private int damage;
    private int speed;
    private Weapon weapon;


    public GameCharacter(String type, int health, int damage, int speed, Weapon weapon) {
        this.type = type;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
        this.weapon = weapon;
    }

    private GameCharacter(GameCharacter original) {
        this.type = original.type;
        this.health =original.health;
        this.damage = original.damage;
        this.speed = original.speed;
        this.weapon = original.weapon;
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
                ", weapon=" + weapon +
                '}';
    }
}
