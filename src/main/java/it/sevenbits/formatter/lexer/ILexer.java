package it.sevenbits.formatter.lexer;

import it.sevenbits.formatter.token.IToken;
import java.io.IOException;
/**
 * Interface representing a lexer for processing source code and producing tokens.
 */
public interface ILexer {
    /**
     * Gets the next token from the source code.
     *
     * @return the next token.
     * @throws IOException if an I/O error occurs while processing the source code.
     */
    IToken getNextToken() throws IOException;
    /**
     * Checks if there are more tokens available in the source code.
     *
     * @return true if there are more tokens, false otherwise.
     * @throws IOException if an I/O error occurs while checking for more tokens.
     */
    boolean hasMoreTokens() throws  IOException;
}
