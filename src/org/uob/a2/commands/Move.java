package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the move command, allowing the player to navigate to a different room in the game world.
 * 
 * <p>
 * The move command checks if the specified direction corresponds to an available exit in the current room.
 * If a matching exit is found, the player's location is updated to the connected room.
 * </p>
 */
public class Move extends Command {
    public Move(String direction){
        super(CommandType.MOVE, direction);
    }

    @Override
    public String execute(GameState gameState){
        if(gameState.getMap().getCurrentRoom().getExit(this.value) != null && !gameState.getMap().getCurrentRoom().getExit(this.value).getHidden()){
            Exit n = gameState.getMap().getCurrentRoom().getExit(this.value);
            gameState.getMap().setCurrentRoom(n.getNextRoom());
                
            return "Moving towards " + this.value + "\n";
        }
        return "No exit found in that direction.";
    }
    

    @Override
    public String toString(){
        return "The Command Type is MOVE and the target item is: " + this.value;
    }

  
}
