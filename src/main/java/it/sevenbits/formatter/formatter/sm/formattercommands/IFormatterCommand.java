package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;

/**
 * Interface for a command in a Formatter.
 * Represents a formatting operation to be applied based on the current and next tokens.
 */
public interface IFormatterCommand {
    /**
     * Executes the formatting command.
     *
     * @param currentToken The current token being processed.
     * @param nextToken    The next token in the sequence.
     * @param writer       The writer used to output the formatted content.
     * @param fm           The FormatterMemory object to store and retrieve formatting information.
     * @throws IOException If an I/O error occurs while executing the command.
     */
    void execute(IToken currentToken, IToken nextToken, IWriter writer, FormatterMemory fm) throws IOException;
}
