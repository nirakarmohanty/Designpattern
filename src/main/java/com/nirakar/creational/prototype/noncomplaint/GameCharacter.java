package com.nirakar.creational.prototype.noncomplaint;

import java.util.List;

public class GameCharacter {

    private String name;
    private String type;
    private int health;
    private int strength;
    private String weapon;
    private String armor;
    private List<String> skills;

    public GameCharacter(String name, String type, int health, int strength,
                         String weapon, String armor, List<String> skills) {
        this.name = name;
        this.type = type;
        this.health = health;
        this.strength = strength;
        this.weapon = weapon;
        this.armor = armor;
        this.skills = skills;
    }

    public void display() {
        System.out.println(name + " | " + type + " | Health: " + health + " | Strength: " + strength +
                " | Weapon: " + weapon + " | Armor: " + armor + " | Skills: " + skills
        );
    }
}
