package org.uob.a2.utils;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

import org.uob.a2.gameobjects.*;

/**
 * Utility class for parsing a game state from a file.
 * 
 * <p>
 * This class reads a structured text file to create a {@code GameState} object,
 * including the player, map, rooms, items, equipment, features, and exits.
 * </p>
 */
public class GameStateFileParser {
    public GameStateFileParser(){}

    public static GameState parse(String filename) throws FileNotFoundException, IOException{
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            
            StringBuilder sb = new StringBuilder();
            String line;
            Room presentRoom = null;
            ArrayList<Room> rooms = new ArrayList<>();

            while((line = reader.readLine()) != null){
                sb.append(line);
                sb.append("*");
            }
            
            ArrayList<String> strings = new ArrayList<>();
            for(String s : sb.toString().split("\\*")){
                strings.add(s);
            }

            Map map = new Map();
            String name = null;

            for(String s: strings){
                //getting the player name
                if(s.trim().startsWith("player")){
                    name = s.replaceAll("player:", "").trim();
                }
                //getting the room, assigning it to present room and adding it to room list
                if(s.trim().startsWith("room")){
                    String object = s.replaceAll("room:", "").trim();
                    String[] info = object.split("\\,");
                    boolean hidden = false;
                    if(info[3].equals("true")){
                        hidden = true;
                    }
                    presentRoom = new Room(info[0], info[1], info[2], hidden);
                    //int elements = strings.indexOf(s);
                    rooms.add(presentRoom);
                }
                //adding an item to the present room
                if(s.trim().startsWith("item")){
                    String itemString = s.replaceAll("item:", "").trim();
                    String[] itemInfo = itemString.split("\\,");
                    boolean hidden = false;
                    if(itemInfo[3].equals("true")){
                        hidden = true;
                    } 
                    Item item = new Item(itemInfo[0], itemInfo[1], itemInfo[2], hidden);
                    if(presentRoom != null){
                        presentRoom.addItem(item);
                    }
                }
                //adding a feature to the present room
                if(s.trim().startsWith("container")){
                    String containerString = s.replaceAll("container:", "").trim();
                    boolean hidden = false;
                    String[] containerInfo = containerString.split("\\,");
                    if(containerInfo[3].equals("true")){
                        hidden = true;
                    } 
                    Container container = new Container(containerInfo[0], containerInfo[1], containerInfo[2], hidden);
                    if(presentRoom != null){
                        presentRoom.addFeature(container);
                    }
                }
                //adding an exit to the present room
                if(s.trim().startsWith("exit")){
                    String exitString = s.replaceAll("exit:", "").trim();
                    boolean hidden = false;
                    String[] exitInfo = exitString.split("\\,");
                    if(exitInfo[4].equals("true")){
                        hidden = true;
                    } 
                    Exit exit = new Exit(exitInfo[0], exitInfo[1], exitInfo[2], exitInfo[3],hidden);
                    if(presentRoom != null){
                        presentRoom.addExit(exit);
                    }   
                }
                //adding an equipment to the present room
                if(s.trim().startsWith("equipment")){
                    String equipmentString = s.replaceAll("equipment:", "").trim();
                    boolean hidden = false;
                    String[] equipmentInfo = equipmentString.split("\\,");
                    if(equipmentInfo[3].equals("true")){
                        hidden = true;
                    }
                    UseInformation useInformation = new UseInformation(false, equipmentInfo[4], equipmentInfo[5], equipmentInfo[6], equipmentInfo[7]);
                    Equipment equipment = new Equipment(equipmentInfo[0], equipmentInfo[1], equipmentInfo[2], hidden, useInformation);
                    if(presentRoom != null){
                        presentRoom.addEquipment(equipment);
                    }    
                    }
            }
            
            //adds all rooms
            for(Room room: rooms){
                map.addRoom(room);
            }
            
            //assigns current room after rooms list is complete
            if(strings.get(1).contains("map")){
                String cr = strings.get(1).replaceAll("map:", "");
                map.setCurrentRoom(cr);
            }

            Player player = new Player(name);
            GameState gameState = new GameState(map, player);
            return gameState;
                  
        } catch (IOException e) {
            throw e;
        }
    }
}