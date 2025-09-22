package it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands;

import it.sevenbits.formatter.formatter.sm.formattercommands.IFormatterCommand;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Command implementation for writing a word format.
 * This command is responsible for writing a word to the output writer with appropriate spacing.
 */
public class WriteSecondWordCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(' ');
        char[] word = currentToken.getLexeme().toCharArray();
        for (int i = 0; i < word.length; i++) {
            writer.write(word[i]);
        }
    }
}