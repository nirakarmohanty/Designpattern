package com.nirakar.creational.prototype.complaint;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter implements Prototype<GameCharacter> {

    private String name;
    private String type;
    private int health;
    private int strength;
    private String weapon;
    private String armor;
    private List<String> skills;

    public GameCharacter(
            String name, String type, int health, int strength, String weapon, String armor, List<String> skills) {
        this.name = name;
        this.type = type;
        this.health = health;
        this.strength = strength;
        this.weapon = weapon;
        this.armor = armor;
        this.skills = new ArrayList<>(skills);
    }

    // Copy Constructor
    private GameCharacter(GameCharacter source) {

        this.name = source.name;
        this.type = source.type;
        this.health = source.health;
        this.strength = source.strength;
        this.weapon = source.weapon;
        this.armor = source.armor;
        // Deep copy of mutable collection
        this.skills = new ArrayList<>(source.skills);
    }

    @Override
    public GameCharacter copy() {
        return new GameCharacter(this);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addSkill(String skill) {
        this.skills.add(skill);
    }

    public void display() {
        System.out.println(name + " | " + type + " | Health: " + health + " | Strength: " + strength +
                " | Weapon: " + weapon + " | Armor: " + armor + " | Skills: " + skills
        );
    }
}
