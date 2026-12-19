package shallowCopy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("WELCOME TO THE GAME");

        GameCharacter gc1= new GameCharacter("Assassin",100,9,50);

        GameCharacter gc2= gc1.copy();
        gc2.setHealth(69);

        System.out.println(gc1);
        System.out.println(gc2);


    }
}