package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the look command, allowing the player to examine various elements of the game world.
 * 
 * <p>
 * The look command can provide details about the current room, its exits, features, or specific items and equipment.
 * Hidden objects are not included in the output unless explicitly revealed.
 * </p>
 */
public class Look extends Command {
    public Look(String item){
        super(CommandType.LOOK, item);
    }

    @Override
    public String execute(GameState gameState){
        switch(this.value){
            case "room":
                String desc = "Description: " + gameState.getMap().getCurrentRoom().getDescription() + "\n";
                desc += "Items: ";
                for(Item x: gameState.getMap().getCurrentRoom().getItems()){
                    if(!x.getHidden()){
                        desc += " ";
                        desc += x.getDescription();
                        desc += "\n";
                    }
                }
                desc += "\n";
                desc += "Equipment: ";
                for(Equipment x: gameState.getMap().getCurrentRoom().getEquipments()){
                    if(!x.getHidden()){
                        desc += " ";
                        desc += x.getDescription();
                        desc += "\n";
                    }
                }
                desc += "\n";
                desc += "Features: ";
                for(Feature x: gameState.getMap().getCurrentRoom().getFeatures()){
                    if(!x.getHidden()){
                        desc += " ";
                        desc += x.getDescription();
                        desc += "\n";
                    }
                }
                desc += "\n";
                desc += "\n";
                desc += "Exits: ";
                for(Exit x: gameState.getMap().getCurrentRoom().getExits()){
                    if(!x.getHidden()){
                        desc += " ";
                        desc += x.getDescription();
                        desc += "\n";
                    }
                }
                return desc;
            case "exits":
                String desc2 = "The available exits are:";
                for(Exit x: gameState.getMap().getCurrentRoom().getExits()){
                    if(!x.getHidden()){
                        desc2 += " ";
                        desc2 += x.getDescription();
                        desc2 += "\n";
                    }
                }
                return desc2;
            case "features":
                String desc3 = "You also see:";
                for(Feature x: gameState.getMap().getCurrentRoom().getFeatures()){
                    if(!x.getHidden()){
                        desc3 += " ";
                        desc3 += x.getId();
                        desc3 += "\n";
                    }
                }
                return desc3;
            default:
                if(gameState.getMap().getCurrentRoom().hasItem(this.value) && !gameState.getMap().getCurrentRoom().getItemByName(this.value).getHidden()){
                    return gameState.getMap().getCurrentRoom().getItemByName(this.value).getDescription();  
                }
                else if(gameState.getMap().getCurrentRoom().hasEquipment(this.value) && !gameState.getMap().getCurrentRoom().getItemByName(this.value).getHidden()){
                    return gameState.getMap().getCurrentRoom().getEquipmentByName(this.value).getDescription();
                }
                else if(gameState.getMap().getCurrentRoom().hasFeature(this.value) && !gameState.getMap().getCurrentRoom().getItemByName(this.value).getHidden()){
                    return gameState.getMap().getCurrentRoom().getFeatureByName(this.value).getDescription(); 
                }
                else{
                    return "";
                }
            }
    }

    @Override
    public String toString(){
        return "The Command Type is LOOK and the target item is: " + this.value;
    }
}
