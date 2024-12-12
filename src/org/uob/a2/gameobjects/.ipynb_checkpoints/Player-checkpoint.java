package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents the player in the game, including their name, inventory, and equipment.
 * 
 * <p>
 * The player can carry items and equipment, interact with the game world, and perform
 * actions using their inventory or equipment.
 * </p>
 */
public class Player {
    private String name;
    private ArrayList<Item> inventory;
    private ArrayList<Equipment> equipment;
    private int puzzles;
    //boolean variable for when game is active
    private boolean active;

    public Player(String name){
        this.name = name;
        this.inventory = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.puzzles = 0;
        this.active = true;
    }

    public boolean isActive(){
        return this.active;
    }

    public void setActive(boolean state){
        this.active = state;
    }

    public int getPuzzles(){
        return this.puzzles;
    }

    public void addPuzzle(){
        this.puzzles++;
    }
   
    public String getName(){
        return this.name;
    }


    //inventory methods
    public ArrayList<Item> getInventory(){
        return inventory;
    }

    public boolean hasItem(String itemName){
        for(Item x : inventory){
            if(x.getName().equals(itemName)){
                return true;
            }
        }
        return false;
    }

    public Item getItem(String itemName){
        for(Item x : inventory){
            if(x.getName().equals(itemName)){
                return x;
            }
        }
        return null;
    }

    public void addItem(Item item){
        inventory.add(item);
    }

    
    //equipment methods
    public ArrayList<Equipment> getEquipment(){
        return equipment;
    }

    public boolean hasEquipment(String equipmentName){
        for(Equipment x : equipment){
            if(x.getName().equals(equipmentName)){
                return true;
            }
        }
        return false;
    }

    public Equipment getEquipment(String equipmentName){
        for(Equipment x : equipment){
            if(x.getName().equals(equipmentName)){
                return x;
            }
        }
        return null;
        
    }

    public void addEquipment(Equipment equipmentName){
        equipment.add(equipmentName);
    }


    /**
     * Returns a string representation of the player's current state, including their name,
     * inventory, and equipment descriptions.
     *
     * @return a string describing the player, their inventory, and equipment
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Player Name: " + this.name + "\nInventory:\n");
        for (Item i : this.inventory) {
            out.append("- ").append(i.getDescription()).append("\n");
        }
        out.append("Equipment:\n");
        for (Equipment e : this.equipment) {
            out.append("- ").append(e.getDescription()).append("\n");
        }
        return out.toString();
    }
}
