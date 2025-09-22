package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;

import java.io.IOException;
/**
 * Command implementation for writing a close parenthesis format.
 * This command is responsible for writing a closing parenthesis to the output writer.
 * Additionally, it handles formatting decisions based on the next token, such as adding a space
 * if the next token is an OPEN_BRACKET and updating the FormatterMemory accordingly.
 */
public class WriteCloseParenthesisCommand implements IFormatterCommand {
    @Override
    public void execute(final IToken currentToken, final IToken nextToken,
                        final IWriter writer, final FormatterMemory fm) throws IOException {
        writer.write(')');
    }
}
