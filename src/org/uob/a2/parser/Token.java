package org.uob.a2.parser;

/**
 * Represents a token in the parsing process, consisting of a {@code TokenType} and an optional value.
 * 
 * <p>
 * Tokens are used to represent the smallest units of meaning in the command input,
 * such as keywords, or variables.
 * </p>
 */
public class Token {
    public Token(TokenType tokenType,
 String value){}

    public Token(TokenType tokenType){}


    public String getTokenType(){
        return "filler";
    }

    public String getValue(){
        return "filler";
    }

    

   
}
