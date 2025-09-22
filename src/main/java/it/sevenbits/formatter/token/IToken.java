package it.sevenbits.formatter.token;

/**
 * Interface representing a token in a lexer.
 */
public interface IToken {
    /**
     * Gets the character representing the lexeme of the token.
     *
     * @return the character representing the lexeme of the token.
     */
    String getLexeme();

    /**
     * Gets the name associated with the token.
     *
     * @return a string representing the name of the token.
     */
    String getName();
}
