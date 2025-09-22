package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Command implementation for writing an equals sign format.
 * This command is responsible for writing an equals sign surrounded by spaces to the output writer.
 */
public class WriteEqualsCommand implements  IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(' ');
        writer.write('=');
        writer.write(' ');
    }
}
