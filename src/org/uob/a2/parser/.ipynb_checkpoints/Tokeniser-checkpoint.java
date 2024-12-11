package org.uob.a2.parser;

import java.util.ArrayList;

/**
 * The {@code Tokeniser} class is responsible for converting a string input into a list of tokens
 * that can be parsed into commands by the game.
 * 
 * <p>
 * The tokeniser identifies keywords, variables, and special symbols, assigning each a {@code TokenType}.
 * </p>
 */
public class Tokeniser {
    private ArrayList<Token> tokens;
    
    public Tokeniser(){
        this.tokens = new ArrayList<>();
    }

    public ArrayList<Token> getTokens(){
        return tokens;
    }

    public void tokenise(String s){
        String[] tokens = s.split("\s");
        Token end = new Token(TokenType.EOL);
        for(String word: tokens){
            switch(word){
                case("move"):
                    Token move = new Token(TokenType.MOVE);
                    this.tokens.add(move);
                    break;
                case("get"):
                    Token get = new Token(TokenType.GET);
                    this.tokens.add(get);
                    break;
                case("use"):
                    Token use = new Token(TokenType.USE);
                    this.tokens.add(use);
                    break;
                case("drop"):
                    Token drop = new Token(TokenType.DROP);
                    this.tokens.add(drop);
                    break;
                case("look"):
                    Token look = new Token(TokenType.LOOK);
                    this.tokens.add(look);
                    break;
                case("status"):
                    Token status = new Token(TokenType.STATUS);
                    this.tokens.add(status);
                    break;
                case("help"):
                    Token help = new Token(TokenType.HELP);
                    this.tokens.add(help);
                    break;
                case("quit"):
                    Token quit = new Token(TokenType.QUIT);
                    this.tokens.add(quit);
                    break;
                case("on"):
                    Token on = new Token(TokenType.PREPOSITION, word);
                    this.tokens.add(on);
                    break;
                case("with"):
                    Token with = new Token(TokenType.PREPOSITION, word);
                    this.tokens.add(with);
                    break;
                case("using"):
                    Token using = new Token(TokenType.PREPOSITION, word);
                    this.tokens.add(using);
                    break;
                case("combine"):
                    Token combine = new Token(TokenType.COMBINE);
                    this.tokens.add(combine);
                    break;
                case("hint"):
                    Token hint = new Token(TokenType.HINT);
                    this.tokens.add(hint);
                    break;
                default:
                    Token var = new Token(TokenType.VAR, word);
                    this.tokens.add(var);   
                    break;
            }
        }
        this.tokens.add(end);
    }

    public void clear(){
        this.tokens.clear();
    }

    public String sanitise(String s){
        String sanitise = s.trim().replaceAll("\s+", " ").toLowerCase();
        return sanitise;
    }

   
}
