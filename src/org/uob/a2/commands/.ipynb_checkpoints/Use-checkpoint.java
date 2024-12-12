package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the use command, allowing the player to use equipment on a specific target in the game.
 * 
 * <p>
 * The use command checks if the player has the specified equipment and whether it can interact with
 * the target. The target can be a feature, item, or the current room, depending on the game context.
 * </p>
 */
public class Use extends Command {
    private String equipmentName;
    
    public Use(String equipmentName, String target){
        super(CommandType.USE, target);
        this.equipmentName = equipmentName;
    }

    @Override
    public String execute(GameState gameState){
        // starting with checks, player has equipment, room has target
        if(gameState.getPlayer().hasEquipment(this.equipmentName)){
            Equipment equipment = gameState.getPlayer().getEquipment(this.equipmentName);
            GameObject target_object = null;
            for(GameObject x: gameState.getMap().getCurrentRoom().getAll()){
                if(this.value.equals(x.getName())){
                    target_object = x;
                }
            }
            if(target_object == null){
                return "Invalid use target: " + this.value;
            }
            else if(equipment.getUseInformation().getTarget().equals(target_object.getId()) ){
                    if(!equipment.getUseInformation().isUsed()){
                        equipment.getUseInformation().setUsed(true);
                        GameObject resulted = null;
                        for(GameObject x: gameState.getMap().getCurrentRoom().getAll()){
                            if(this.value.equals(x.getName())){
                                resulted = x;
                            }
                        }
                        if(resulted != null){
                            GameObject outcome = null;
                            for(GameObject x: gameState.getMap().getCurrentRoom().getAll()){
                                if(equipment.getUseInformation().getResult().equals(x.getId())){
                                    outcome = x;
                                }
                            }
                            if(outcome!=null){
                                outcome.setHidden(false);
                            }
                            gameState.getPlayer().addPuzzle();
                            String result = equipment.getUseInformation().getMessage();
                            return result;
                        }
                        //String result = equipment.getUseInformation().getMessage();
                        //return result;
                        return this.value + " does not exist";
                    }
                    return "You have already used " + this.equipmentName;
                }
                return "Invalid use target: " + this.value;
            }
        return "You do not have " + this.equipmentName;
    }

    @Override
    public String toString(){
        return "The Command Type is USE and attempting to use equipment on target: " + this.equipmentName + " on " + this.value;
    }
}

