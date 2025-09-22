package it.sevenbits.formatter.formatter.sm.formattercommands.afterParenthesisCommands;

import it.sevenbits.formatter.formatter.sm.formattercommands.IFormatterCommand;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Implementation of the {@code IFormatterCommand} interface for handling the scenario where a string follows an open parenthesis.
 * This command writes the string content to the output.
 */
public class WriteAfterParenthesisStringCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        char[] word = currentToken.getLexeme().toCharArray();
        for (int i = 0; i < word.length; i++) {
            writer.write(word[i]);
        }
    }
}
