package com.nirakar.creational.prototype.complaint;

public class PrototypeGameDemo {

    public static void main(String[] args) {

        // Create prototypes
        GameCharacter warriorPrototype = GameCharacterFactory.createWarrior();

        GameCharacter archerPrototype = GameCharacterFactory.createArcher();

        GameCharacter magePrototype = GameCharacterFactory.createMage();

        // Clone Warrior
        GameCharacter warrior1 = warriorPrototype.copy();

        warrior1.setName("Thor");

        GameCharacter warrior2 = warriorPrototype.copy();

        warrior2.setName("Hulk");

        // Clone Archer
        GameCharacter archer1 = archerPrototype.copy();

        archer1.setName("Robin");

        // Clone Mage
        GameCharacter mage1 = magePrototype.copy();

        mage1.setName("Merlin");

        // Display characters
        warrior1.display();
        warrior2.display();
        archer1.display();
        mage1.display();
    }
}
