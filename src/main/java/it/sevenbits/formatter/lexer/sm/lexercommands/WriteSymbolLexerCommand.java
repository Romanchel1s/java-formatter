package it.sevenbits.formatter.lexer.sm.lexercommands;

import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;
/**
 * Lexer command for writing a symbol to the StringBuilder.
 */
public class WriteSymbolLexerCommand implements ILexerCommand {
    @Override
    public void execute(final StringBuilder sb, final char currentSymbol, final IReader reader,
                        final SymbolBuffer buffer) throws IOException {
        sb.append(currentSymbol);
    }
}
