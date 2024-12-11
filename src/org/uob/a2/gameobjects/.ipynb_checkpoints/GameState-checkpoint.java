package org.uob.a2.gameobjects;

/**
 * Represents the current state of the game, including the map and the player.
 * 
 * <p>
 * The game state contains all necessary information about the game's progress, such as
 * the player's status and the state of the game map. 
 * </p>
 */
public class GameState {
    private Map map;
    private Player player;
    private int score;

    public GameState(){
        this.map = null;
        this.player = null;
        this.score = 15;
    }

    public GameState(Map map, Player player){
        this.map = map;
        this.player = player;
    }

    public int getScore(){
        int score = this.score - this.map.getRoomsVisited() + (10*this.player.getPuzzles());
        return score;
    }

    public Map getMap(){
        return this.map;
    }

    public Player getPlayer(){
        return this.player;
    }

    
    /**
     * Returns a string representation of the game state, including the map and player details.
     *
     * @return a string describing the game state
     */
    @Override
    public String toString() {
        return "GameState {" +
               "map=" + (map != null ? map.toString() : "null") + ", " +
               "player=" + (player != null ? player.toString() : "null") +
               '}';
    }
}
