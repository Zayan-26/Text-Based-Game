package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the help command, providing the player with instructions or information
 * about various topics related to the game.
 * 
 * <p>
 * The help command displays information on how to play the game, including details about 
 * available commands, their syntax, and their purpose.
 * </p>
 */
public class Help extends Command {
    public Help(String topic){
        super(CommandType.HELP, topic);
    }

    @Override
    public String execute(GameState gameState){
        if(this.value == null){
            return "Welcome to the game!\nHere are the available commands:\n- MOVE: Allows you to move to a different location (e.g., 'move south').\n- LOOK: Look around the room you are currrently in or inspect an item/equipment.\n- GET: Pick up an item in the current room (e.g., 'get key').\n- DROP: Drop an item/equipment from your inventory (e.g., 'drop crowbar').\n- USE: Use an item in your inventory (e.g., 'use crowbar' or 'use crowbar on door').\n- STATUS: Check your current status, including inventory (e.g., 'status player' or 'status inventory').\n- COMBINE: Combine two or four items in your inventory.\n- HINT: Get a hint depending on the room you are in\n- HELP: Display the displayed help information or get help on a specific topic (e.g., 'help move').\n- QUIT: Exit the game.\nThat is all. Enjoy the game and good luck at completing it!";
        }
        
        switch(this.value){
            case "move":
                return "MOVE Command: Use the 'move' command followed by a direction.";
            case "look":
                return "LOOK Command: Use the 'look' command followed up one of the following:\n'room' to display the room description and all visible objects.\n'exits' to list the visible exits in the room.\n'features' to list additional visible features in the room.\nAny item, feature, or equipment name to display a description of that object.";
            case "get":
                return "GET Command: Use the 'get' command followed by the item or equipment you wish to pick up.";
            case "use":
                return "USE Command: Use the 'use' command followed up by the name of the equipment to be used.";
            case "status":
                return "STATUS Command: Use the 'status' command followed up the topic to retrieve the status for which can be inventory, player or an item name.";
            case "quit":
                return "QUIT Command: Use the 'quit' command to quit the game.";
            default:
                return "No help available for the topic: " + this.value;
        }
    }

    @Override
    public String toString(){
        return "The Command Type is HELP and the target topic is: " + this.value;
    }

  
}
