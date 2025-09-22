package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;

/**
 * Command implementation for writing a string format.
 * This command is responsible for writing the characters of the provided string token to the output writer.
 */
public class WriteStringCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        char[] string = currentToken.getLexeme().toCharArray();
        for (int i = 0; i < string.length; i++) {
            writer.write(string[i]);
        }
    }
}
