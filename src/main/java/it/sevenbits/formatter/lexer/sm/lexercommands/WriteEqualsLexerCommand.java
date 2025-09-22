package it.sevenbits.formatter.lexer.sm.lexercommands;

import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;

public class WriteEqualsLexerCommand implements ILexerCommand {
    @Override
    public void execute(final StringBuilder sb, final char symbol, final IReader reader,
                        final SymbolBuffer buffer) throws IOException {
        char currentSymbol = symbol;
        while (currentSymbol == '=') {
            sb.append(currentSymbol);
            currentSymbol = reader.read();
        }
        buffer.addToBuffer(currentSymbol);
    }
}
