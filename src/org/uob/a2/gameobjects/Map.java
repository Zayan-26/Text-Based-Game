package org.uob.a2.gameobjects;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.*;
import java.nio.file.*;

import org.uob.a2.utils.*;

/**
 * Represents the game map, which consists of a collection of rooms and the current room the player is in.
 * 
 * <p>
 * The map allows for navigation between rooms, adding new rooms, and managing the current room context.
 * </p>
 */
public class Map {
    private ArrayList<Room> rooms;
    private Room currentRoom;
    private int roomsVisited;
    private char[][] outside;
    private char[][] floor1;
    private char[][] floor2;
    final private char empty = '.';


    public Map(){
        this.rooms = new ArrayList<>();
        this.roomsVisited = -1;

        this.outside = new char[3][3];
        this.floor1 = new char[3][3];
        this.floor2 = new char[3][3];

        for(int i = 0; i<3; i++){
            for(int j=0; j<3; j++){
                outside[i][j] = empty;
                floor1[i][j] = empty;
                floor2[i][j] = empty;
            }
        }
        outside[0][1] = 'S';
        outside[1][2] = 'H';

        floor1[2][0] = 'K';
        floor1[1][0] = 'S';
        floor1[2][2] = 'L';
        floor1[1][2] = 'N';
        floor1[0][0] = '^';
        floor1[0][1] = '^';
        floor1[0][2] = '^';

        floor1[2][0] = 'T';
        floor1[1][0] = 'S';
        floor1[2][2] = 'B';
        floor1[1][2] = 'N';
        floor1[0][1] = '*';
        
    
    }

    public String displayOutside(){
        String mapDisplay = "";
        for(int i = 0; i<3; i++){
            for(int j=0; j<3; j++){
                mapDisplay += outside[i][j];
            }
            mapDisplay += "\n";
        }
        return mapDisplay;
    }

    public String displayFloor1(){
        String mapDisplay = "";
        for(int i = 0; i<3; i++){
            for(int j=0; j<3; j++){
                mapDisplay += floor1[i][j];
            }
            mapDisplay += "\n";
        }
        return mapDisplay;
    }
    
    public String displayFloor2(){
        String mapDisplay = "";
        for(int i = 0; i<3; i++){
            for(int j=0; j<3; j++){
                mapDisplay += floor2[i][j];
            }
            mapDisplay += "\n";
        }
        return mapDisplay;
    }

    public int getRoomsVisited(){
        return this.roomsVisited;
    }

    public Room getCurrentRoom(){
        return this.currentRoom;
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

    public void setCurrentRoom(String roomId){
        for(Room x : rooms){
            if(x.getId().equals(roomId)){
                roomsVisited++;
                currentRoom = x;
            }
        }
    }

    /**
     * Returns a string representation of the map, including all rooms.
     *
     * @return a string describing the map and its rooms
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Map:\n");
        for (Room r : this.rooms) {
            out.append(r.toString()).append("\n");
        }
        return out.toString();
    }
}

