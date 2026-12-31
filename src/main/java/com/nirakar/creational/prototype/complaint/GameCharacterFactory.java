package com.nirakar.creational.prototype.complaint;

import java.util.Arrays;

public class GameCharacterFactory {

    public static GameCharacter createWarrior() {
        return new GameCharacter("Warrior Template", "Warrior", 100,
                90, "Sword", "Heavy Armor", Arrays.asList("Slash", "Shield")
        );
    }

    public static GameCharacter createArcher() {
        return new GameCharacter("Archer Template", "Archer", 80,
                70, "Bow", "Light Armor", Arrays.asList("Arrow Shot", "Quick Move")
        );
    }

    public static GameCharacter createMage() {
        return new GameCharacter("Mage Template", "Mage", 70,
                95, "Magic Staff", "Magic Robe", Arrays.asList("Fireball", "Lightning")
        );
    }
}
