package it.sevenbits.formatter.lexer.sm.lexercommands;

import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;
/**
 * Interface for lexer commands that define specific actions during the lexing process.
 */
public interface ILexerCommand {
    /**
     * Executes the lexer command based on the given parameters.
     *
     * @param sb      The StringBuilder to append the lexeme to.
     * @param symbol  The current symbol being processed.
     * @param reader  The reader used for reading additional symbols if needed.
     * @param buffer  The buffer used for storing symbols during lexing.
     * @throws IOException If an I/O error occurs while executing the lexer command.
     */
    void execute(StringBuilder sb, char symbol, IReader reader, SymbolBuffer buffer) throws IOException;
}
