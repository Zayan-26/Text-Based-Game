package org.uob.a2;

import java.util.Scanner;
import java.io.*;

import org.uob.a2.commands.*;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {
    public static void main(String[] args) throws FileNotFoundException, IOException, CommandErrorException{
        Scanner scanner = new Scanner(System.in);

        Tokeniser tokeniser = new Tokeniser();
        Parser parser = new Parser();

        //file setup
        File file = new File("/jupyter/work/CourseWork/zma407/src/org/uob/a2/data.txt");
        GameState gameState = GameStateFileParser.parse("/jupyter/work/CourseWork/zma407/src/org/uob/a2/data.txt");

        while(gameState.getPlayer().isActive()){
        String input = scanner.nextLine();
        tokeniser.tokenise(tokeniser.sanitise(input));
        System.out.println(parser.parse(tokeniser.getTokens()).execute(gameState));
        tokeniser.clear();
        if(gameState.getPlayer().hasItem("brooch")){
            System.out.println("You have successfully beaten the game");
            Quit quit = new Quit();
            System.out.println(quit.execute(gameState));
        }
        }
    }
}
