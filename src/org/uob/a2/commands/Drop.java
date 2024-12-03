package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the drop command, allowing the player to drop an item from their inventory into the current room.
 * 
 * <p>
 * This command checks if the player possesses the specified item and, if so, removes it from their inventory
 * and adds it to the current room. If the player does not have the item, an error message is returned.
 * </p>
 */
public class Drop extends Command {
    
    public Drop(String item){
        super(CommandType.DROP, item);
    }

    @Override
    public String execute(GameState gameState){
        if(gameState.getPlayer().hasItem(this.value)){
            Item Item = gameState.getPlayer().getItem(this.value);
            gameState.getPlayer().getInventory().remove(Item);
            gameState.getMap().getCurrentRoom().addItem(Item);
            return "You drop: " + this.value;
        }
        else if(gameState.getPlayer().hasEquipment(this.value)){
            Equipment equipment= gameState.getPlayer().getEquipment(this.value);
            gameState.getPlayer().getEquipment().remove(equipment);
            gameState.getMap().getCurrentRoom().addEquipment(equipment);
            return "You drop: " + this.value;
        }
        else{
            return "You cannot drop " + this.value;
        }
    }

    @Override
    public String toString(){
        return "The Command Type is DROP and the target item is: " + this.value;
    }

   
}
