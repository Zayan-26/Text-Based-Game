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
        super(CommandType.GET, direction);
    }

    @Override
    public String execute(GameState gameState){
        return "execute method";
    }

    @Override
    public String toString(){
        return "The Command Type is MOVE and the target item is: " + this.value;
    }

  
}
