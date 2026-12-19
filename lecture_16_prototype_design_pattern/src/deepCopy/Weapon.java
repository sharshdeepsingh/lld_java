package deepCopy;

import shallowCopy.Prototype;

public class Weapon implements Prototype<Weapon> {

    private String name;
    private int damage;


    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    private Weapon(Weapon original) {
        this.name = original.name;
        this.damage = original.damage;
    }


    @Override
    public Weapon copy() {
        return new Weapon(this);
    }


    @Override
    public String toString() {
        return "Weapon{" +
                "name='" + name + '\'' +
                ", damage=" + damage +
                '}';
    }
}
