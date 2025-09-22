package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;
import it.sevenbits.formatter.tools.AddIndent;

import java.io.IOException;
/**
 * Command implementation for writing a close bracket format.
 * This command is responsible for writing a close bracket to the output writer with appropriate indentation.
 */
public class WriteCloseBracketCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        fm.minusBracketCounter();
        char[] indent = new AddIndent().addIndent(fm.getBracketCounter()).toCharArray();
        for (int i = 0; i < indent.length - 1; i++) {
            writer.write(indent[i]);
        }
        writer.write('}');
        writer.write('\n');
    }
}
