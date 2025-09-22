package it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands;

import it.sevenbits.formatter.formatter.sm.formattercommands.IFormatterCommand;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Implementation of the {@code IFormatterCommand} interface for handling the scenario where a semicolon follows a word.
 * This command writes a semicolon and a newline to the output.
 */
public class WriteAfterWordSemicolonCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(';');
        writer.write('\n');
    }
}
