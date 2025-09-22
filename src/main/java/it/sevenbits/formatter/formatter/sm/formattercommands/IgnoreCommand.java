package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Command implementation for ignoring a token in the formatting process.
 * This command is responsible for taking no action when executed.
 */
public class IgnoreCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {

    }
}
