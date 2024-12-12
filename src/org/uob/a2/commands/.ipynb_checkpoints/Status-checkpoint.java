package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the status command, allowing the player to retrieve information
 * about their inventory, specific items, or their overall status.
 * 
 * <p>
 * The status command can display a list of items in the player's inventory, 
 * provide details about a specific item, or show the player's general status.
 * </p>
 */
public class Status extends Command {
    public Status(String topic){
        super(CommandType.STATUS, topic);
    }

    @Override
    public String execute(GameState gameState){
        switch(this.value){
            case("inventory"):
                String inventory = "status inventory:\n";
                inventory += "You have the following items:\n";
                for(Item x: gameState.getPlayer().getInventory())
                    inventory += "- " + x.getName() + "\n";
                inventory += "You have the following equipment:\n";
                for(Equipment x: gameState.getPlayer().getEquipment())
                    inventory += "- " + x.getName() + "\n";     
                return inventory;
            case("player"):
                String player = "status player:\n";
                player += "Player Name: ";
                player += gameState.getPlayer().getName() + "\n";
                player += "Inventory:\n";
                for(Item x: gameState.getPlayer().getInventory())
                    player += "- " + x.getDescription() + "\n";
                for(Equipment x: gameState.getPlayer().getEquipment())
                    player += "- " + x.getDescription() + "\n";
                return player;
            //additional feature status map
            case("map"):
                String roomName = gameState.getMap().getCurrentRoom().getId();
                if(roomName.equals("outside") || roomName.equals("shed")){
                    return gameState.getMap().displayOutside();
                }
                else if(roomName.equals("nursery") || roomName.equals("kitchen") || roomName.equals("lounge") || roomName.equals("storage") || roomName.equals("house") || roomName.equals("hallway1")){
                    return gameState.getMap().displayFloor1();
                }
                return gameState.getMap().displayFloor2();
            //additional feature status score
            case("score"):
                return "Score: " + String.valueOf(gameState.getScore());
            default:
                if(gameState.getPlayer().hasItem(this.value)){
                    Item item = gameState.getPlayer().getItem(this.value);
                    return item.getDescription();
                }
                else if(gameState.getPlayer().hasEquipment(this.value)){
                    Equipment equipment = gameState.getPlayer().getEquipment(this.value);
                    return equipment.getDescription();
                }
                else{
                    return "";
                }
        }
    }

    @Override
    public String toString(){
        return "The Command Type is HELP and the target item is: " + this.value;
    }

  
}
