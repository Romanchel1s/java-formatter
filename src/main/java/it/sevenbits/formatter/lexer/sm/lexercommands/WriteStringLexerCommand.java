package it.sevenbits.formatter.lexer.sm.lexercommands;

import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.processing.IReader;

import java.io.IOException;
/**
 * Implementation of the ILexerCommand interface for handling the processing of strings in the lexer.
 * This command appends characters to a StringBuilder until the closing double-quote (") is encountered.
 */
public class WriteStringLexerCommand implements ILexerCommand {
    @Override
    public void execute(final StringBuilder sb, final char symbol, final IReader reader,
                        final SymbolBuffer buffer) throws IOException {
        char currentSymbol = symbol;
        sb.append(currentSymbol);
        currentSymbol = reader.read();
        while (!symbolIsEqual(currentSymbol, '"')) {
            sb.append(currentSymbol);
            currentSymbol = reader.read();
        }
        sb.append(currentSymbol);
    }

    private boolean symbolIsEqual(final char symbol1, final char symbol2) {
        return symbol1 == symbol2;
    }
}
