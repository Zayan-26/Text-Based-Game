package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the quit command, allowing the player to exit the game.
 * 
 * <p>
 * The quit command signals the end of the game session and provides a summary of the player's
 * current status before termination.
 * </p>
 */
public class Quit extends Command {
    public Quit(){}

    @Override
    public String execute(GameState gameState){
        gameState.getPlayer().setActive(false);
        String quit = "Game over:\n";
        quit += "Score: " + gameState.getScore() + "\n";
        quit += "Player Name: ";
        quit += gameState.getPlayer().getName() + "\n";
        quit += "Inventory:\n";
        for(Item x: gameState.getPlayer().getInventory())
            quit += "- " + x.getDescription() + "\n";
        for(Equipment x: gameState.getPlayer().getEquipment())
            quit += "- " + x.getDescription() + "\n";
        return quit;
    }


 
}
