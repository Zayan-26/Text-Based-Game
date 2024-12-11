package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents a room in the game, which is a type of {@code GameObject}.
 * 
 * <p>
 * Rooms can have items, equipment, features, and exits. They also manage navigation
 * and interactions within the game world.
 * </p>
 */
public class Room extends GameObject {
    private ArrayList<Item> items;
    private ArrayList<Equipment> equipment;
    private ArrayList<Feature> features;
    private ArrayList<Exit> exits;
        
    
    public Room(String id, String name, String description, boolean hidden){
        super(id, name, description, hidden);
        this.items = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.features = new ArrayList<>();
        this.exits = new ArrayList<>();
    }

    /**
     * Returns a string representation of the room, including its contents and description.
     *
     * @return a string describing the room
     */
    @Override
    public String toString() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nIn the room there is: ";
        for (Item i : this.items) {
            out += i + "\n";
        }
        for (Equipment e : this.equipment) {
            out += e + "\n";
        }
        for (Feature f : this.features) {
            out += f + "\n";
        }
        for (Exit e : this.exits) {
            out += e + "\n";
        }
        return out + "\n";
    }

    @Override
    public void setName(String name){
        this.name = name;
    }

    @Override
    public void setDescription(String description){
        this.description = description;
    }

    @Override
    public String getName(){
        return this.name;
    }

    @Override
    public String getDescription(){
        return this.description;
    }

    // all methods relating to exits
    public ArrayList<Exit> getExits(){
        return exits;
    }

    public Exit getExit(String id){
        for(Exit x : exits){
            if(x.getId().equals(id)){
                return x;
            }
        }
        return null;
    }
    
    public void addExit(Exit exit){
        exits.add(exit);
    }

    //all methods relating to items
    public ArrayList<Item> getItems(){
        return items;
    }

    public Item getItem(String id){
        for(Item x : items){
            if(x.getId().equals(id)){
                return x;
            }
        }
        return null;
    }

    public Item getItemByName(String name){
        for(Item x : items){
            if(x.getName().equals(name)){
                return x;
            }
        }
        return null;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public boolean hasItem(String itemName){
        for(Item x : items){
            if(x.getName().equals(itemName)){
                return true;
            }
        }
        return false;
    }
    
    
    //all methods relating to features
    public Feature getFeatureByName(String name){
        for(Feature x : features){
            if(x.getName().equals(name)){
                return x;
            }
        }
        return null;
    }

    public Feature getFeature(String id){
        for(Feature x : features){
            if(x.getId().equals(id)){
                return x;
            }
        }
        return null;
    }

    public ArrayList<Feature> getFeatures(){
        return features;
    }

    public void addFeature(Feature feature){
        features.add(feature);
    }

    public boolean hasFeature(String name){
        for(Feature x : features){
            if(x.getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    //all methods relating to equipment
    public ArrayList<Equipment> getEquipments(){
        return equipment;
    }

    public Equipment getEquipmentByName(String name){
        for(Equipment x : equipment){
            if(x.getName().equals(name)){
                return x;
            }
        }
        return null;
    }

    public Equipment getEquipment(String id){
        for(Equipment x : equipment){
            if(x.getId().equals(id)){
                return x;
            }
        }
        return null;
    }

    public void addEquipment(Equipment newEquipment){
        equipment.add(newEquipment);
    }

    public boolean hasEquipment(String name){
        for(Equipment x : equipment){
            if(x.getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    //other methods
    public ArrayList<GameObject> getAll(){
        ArrayList<GameObject> everything = new ArrayList<>();
        everything.addAll(items);
        everything.addAll(equipment);
        everything.addAll(features);
        everything.addAll(exits);
        return everything;

    }
}
