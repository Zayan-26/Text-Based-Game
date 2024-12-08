package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {
    public Get(String item){
        super(CommandType.GET, item);
    }

    @Override
    public String execute(GameState gameState){
        if(gameState.getPlayer().hasItem(this.value) || gameState.getPlayer().hasEquipment(this.value)){
            return "You already have " + this.value;
        }
        else if(gameState.getMap().getCurrentRoom().hasItem(this.value) && !gameState.getPlayer().hasItem(this.value)){
            Item object = gameState.getMap().getCurrentRoom().getItemByName(this.value);
            gameState.getPlayer().addItem(object);
            gameState.getMap().getCurrentRoom().getItems().remove(object);
            return "You pick up: " + this.value;
        }
        else if(gameState.getMap().getCurrentRoom().hasEquipment(this.value)){
            Equipment equipment = gameState.getMap().getCurrentRoom().getEquipmentByName(this.value);
            gameState.getPlayer().addEquipment(equipment);
            gameState.getMap().getCurrentRoom().getEquipments().remove(equipment);
            return "You pick up: " + this.value;
        }
        else{
            return "No " + this.value + " to get.";

        }
    }

    @Override
    public String toString(){
        return "The Command Type is GET and the target item is: " + this.value;
    }

   
}
