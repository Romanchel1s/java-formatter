package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Command implementation for writing a single symbol format.
 * This command is responsible for writing the first character of the current token to the output writer.
 */
public class WriteSingleSymbolCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(currentToken.getLexeme().charAt(0));
    }
}
