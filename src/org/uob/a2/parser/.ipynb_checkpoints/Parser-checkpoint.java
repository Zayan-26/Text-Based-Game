package org.uob.a2.parser;

import java.util.ArrayList;

import org.uob.a2.commands.*;

/**
 * The {@code Parser} class processes a list of tokens and converts them into {@code Command} objects
 * that can be executed by the game.
 * 
 * <p>
 * The parser identifies the type of command from the tokens and creates the appropriate command object.
 * If the command is invalid or incomplete, a {@code CommandErrorException} is thrown.
 * </p>
 */
public class Parser {
    public Parser(){}

    public Command parse(ArrayList<Token> tokens) throws CommandErrorException{
        try{
            if(tokens.get(0).getTokenType() == TokenType.MOVE){
                Move move = new Move(tokens.get(1).getValue());
                return move;
            }
            else if(tokens.get(0).getTokenType() == TokenType.GET){
                Get get = new Get(tokens.get(1).getValue());
                return get;
            }
            else if(tokens.get(0).getTokenType() == TokenType.DROP){
                Drop drop = new Drop(tokens.get(1).getValue());
                    return drop;
            }
            else if(tokens.get(0).getTokenType() == TokenType.LOOK){
                Look look = new Look(tokens.get(1).getValue());
                return look;
            }
            else if(tokens.get(0).getTokenType() == TokenType.STATUS){
                Status status = new Status(tokens.get(1).getValue());
                return status;
            }
            else if(tokens.get(0).getTokenType() == TokenType.HELP){
                if(tokens.get(1).getTokenType() == TokenType.EOL){
                    Help help = new Help(null);
                    return help;
                }
                else{
                    Help help2 = new Help(tokens.get(1).getValue());
                    return help2;
                }
            }
            else if(tokens.get(0).getTokenType() == TokenType.QUIT){
                Quit quit = new Quit();
                return quit;
            }
            else if(tokens.get(0).getTokenType() == TokenType.COMBINE){
                if(tokens.size() == 4){
                    Combine combine = new Combine(tokens.get(1).getValue(), tokens.get(2).getValue());
                    return combine;
                }
                Combine combine = new Combine(tokens.get(1).getValue(), tokens.get(2).getValue(), tokens.get(3).getValue(), tokens.get(4).getValue());
                return combine;
            }
            else if(tokens.get(0).getTokenType() == TokenType.HINT){
                Hint hint = new Hint();
                return hint;
            }
            else{
                String target = null;
                for(int i=2; i < tokens.size(); i++){
                    if(tokens.get(i).getTokenType() == TokenType.VAR){
                        target = tokens.get(i).getValue();
                    }
                }
                Use use = new Use(tokens.get(1).getValue(), target);
                return use;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new CommandErrorException("Token list is missing required elements");
        }
    } 
}
