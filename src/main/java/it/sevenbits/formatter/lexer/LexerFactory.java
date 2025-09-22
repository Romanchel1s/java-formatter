package it.sevenbits.formatter.lexer;

import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;

/**
 * Factory for creating lexer instances
 */
public class LexerFactory implements ILexerFactory {
    @Override
    public ILexer createLexer(final IReader reader) throws IOException {
        ILexer lexer = new Lexer(reader);
        return lexer;
    }
}
