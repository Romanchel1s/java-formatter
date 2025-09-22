package it.sevenbits.formatter.lexer;

import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;

/**
 * Interface representing a factory for creating lexer instances.
 */
public interface ILexerFactory {
    /**
     * Creates a new lexer instance for processing source code from the provided reader.
     *
     * @param reader the reader for the source code.
     * @return a new lexer instance.
     * @throws IOException if an I/O error occurs while creating the lexer.
     */
    ILexer createLexer(IReader reader) throws IOException;
}
