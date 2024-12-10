package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;


public class Combine extends Command {
    private String item1;
    private String item2;
    
    public Combine(String item1, String item2, String itemResult){
        super(CommandType.COMBINE, itemResult);
        this.item1 = item1;
        this.item2 = item2;
    }

    @Override
    public String execute(GameState gameState){
        return "";
    }

    @Override
    public String toString(){
        return "The Command Type is COMBINE and attempting to combine two items: " + this.item1 + " and " + this.item2;
    }
}