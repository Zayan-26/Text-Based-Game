package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;


public class Combine extends Command {
    private String item2;
    private String item3;
    private String item4;
    
    public Combine(String item1, String item2){
        super(CommandType.COMBINE, item1);
        this.item2 = item2;
    }

    public Combine(String item1, String item2, String item3, String item4){
        super(CommandType.COMBINE, item1);
        this.item2 = item2;
        this.item3 = item3;
        this.item4 = item4;
    }

    @Override
    public String execute(GameState gameState){
        //create set combinations of item that show a hidden equipment piece
        //create axe in outside room
        if(gameState.getPlayer().hasItem(this.value) && gameState.getPlayer().hasItem(this.item2)){
            Item first = gameState.getPlayer().getItem(this.value);
            Item second = gameState.getPlayer().getItem(this.item2);
            if(first.getId().equals("branch") && second.getId().equals("stone") || first.getId().equals("stone") && second.getId().equals("branch")){
                if(gameState.getMap().getCurrentRoom().getId().equals("outside")){
                    gameState.getPlayer().getInventory().remove(first);
                    gameState.getPlayer().getInventory().remove(second);
                    gameState.getMap().getCurrentRoom().getEquipment("axe").setHidden(false);
                    gameState.getPlayer().addPuzzle();
                    return "You have created a piece of equipment! Try looking in the curent room.";
                }
                return "Try combining items in a different room.";
            }
            return "The items, " + this.value + " and " + this.item2 + ", cannot be combined";
        }
        //creating vault key in hallway 3
        if(this.item3 != null && this.item4 != null){
            if(gameState.getPlayer().hasItem(this.value) && gameState.getPlayer().hasItem(this.item2) && gameState.getPlayer().hasItem(this.item3) && gameState.getPlayer().hasItem(this.item4)){
                Item first = gameState.getPlayer().getItem(this.value);
                Item second = gameState.getPlayer().getItem(this.item2); 
                Item third = gameState.getPlayer().getItem(this.item3);
                Item fourth = gameState.getPlayer().getItem(this.item4);
                if(first.getId().equals("shard1") && second.getId().equals("shard2") && third.getId().equals("shard3") && fourth.getId().equals("shard4")){
                    if(gameState.getMap().getCurrentRoom().getId().equals("vault")){
                        gameState.getPlayer().getInventory().remove(first);
                        gameState.getPlayer().getInventory().remove(second);
                        gameState.getPlayer().getInventory().remove(third);
                        gameState.getPlayer().getInventory().remove(fourth);
                        gameState.getMap().getCurrentRoom().getEquipment("MasterKey").setHidden(false);
                        gameState.getPlayer().addPuzzle();
                        return "You have created a piece of equipment! Try looking in the curent room.";
                    }
                    return "Try combining items in a different room.";
                }
                return "The items, " + this.value + " and " + this.item2 + ", cannot be combined";

            }
        }

        return "You do not have the items or items do not exist.";
        
    }

    @Override
    public String toString(){
        if(this.item3 !=null){
            return "The Command Type is COMBINE and attempting to combine four items: " + this.value + ",  " + this.item2 + ", " + this.item3 + " and " + this.item4;
        }
        return "The Command Type is COMBINE and attempting to combine two items: " + this.value + " and " + this.item2;
    }
}