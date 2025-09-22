package it.sevenbits.formatter.lexer.sm.lexercommands;

import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;
/**
 * Lexer command for writing a word to the StringBuilder.
 */
public class WriteWordLexerCommand implements ILexerCommand {
    @Override
    public void execute(final StringBuilder sb, final char symbol, final IReader reader,
                        final SymbolBuffer buffer) throws IOException {
        char currentSymbol = symbol;
        while (Character.isLetter(currentSymbol) || currentSymbol == '.') {
            sb.append(currentSymbol);
            currentSymbol = reader.read();
        }
        buffer.addToBuffer(currentSymbol);
    }
}
