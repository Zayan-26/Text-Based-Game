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
public class Hint extends Command {
    public Hint(){}

    @Override
    public String execute(GameState gameState){
        String roomId = gameState.getMap().getCurrentRoom().getId();
        
        switch(roomId){
            case "outside":
                return "Search other rooms and maybe try combine some items." ;
            case "house":
                return "Try to explore other rooms.";
            case "hallway1":
                return "Try to explore other rooms.";
            case "hallway2":
                return "Try to explore other rooms.";
            case "hallway3":
                return "Try to combine certain items in this area to create an important piece of equipment...";
            case "kitchen":
                return "Try to look for items in other rooms.";
            case "nursery":
                return "Try look if there is any items to collect.";
            case "storage":
                return "Try look if there is any items to collect.";
            case "lounge":
                return "Try look if there is any items to collect.";
            case "theatre":
                return "Try to look for items in other rooms.";
            case "bedroom":
                return "Try to look for items in other rooms.";
            case "study":
                return "Try look if there is any items to collect.";
            case "bathroom":
                return "Try to look for items in other rooms.";
            default: //default is the hint for the vault room
                return "Collect an important item from this room.";
        }
    }

    @Override
    public String toString(){
        return "The Command Type is HINT:";
    }
  
}