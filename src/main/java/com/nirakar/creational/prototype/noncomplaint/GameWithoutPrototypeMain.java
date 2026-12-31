package com.nirakar.creational.prototype.noncomplaint;

import java.util.Arrays;

public class GameWithoutPrototypeMain {

    public static void main(String[] args) {

        GameCharacter warrior1 =
                new GameCharacter("Thor", "Warrior", 100, 90,
                        "Sword", "Heavy Armor", Arrays.asList("Slash", "Shield")
                );

        GameCharacter warrior2 =
                new GameCharacter("Hulk", "Warrior", 100, 90,
                        "Sword", "Heavy Armor", Arrays.asList("Slash", "Shield")
                );

        GameCharacter archer1 =
                new GameCharacter("Robin", "Archer", 80, 70,
                        "Bow", "Light Armor", Arrays.asList("Arrow Shot", "Quick Move")
                );

        System.out.println("Warrior 1 :");
        warrior1.display();
        System.out.println("warrior 2 :");
        warrior2.display();
        System.out.println("Archer 1 :");
        archer1.display();

    }
}
