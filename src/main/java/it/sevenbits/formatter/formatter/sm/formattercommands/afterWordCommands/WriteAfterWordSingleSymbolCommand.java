package it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands;

import it.sevenbits.formatter.formatter.sm.formattercommands.IFormatterCommand;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Implementation of the {@code IFormatterCommand} interface for handling the scenario where a single symbol follows a word.
 * This command writes the single symbol to the output.
 */
public class WriteAfterWordSingleSymbolCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(currentToken.getLexeme().charAt(0));
    }
}
