package it.sevenbits.formatter.lexer.sm.lexerstates;
/**
 * The {@code LexerSignal} class provides signal names for the lexer based on input symbols.
 * It helps identify the type of tokenization or state transition needed during lexical analysis.
 */
public class LexerSignal {
    /**
     * Constructs a new {@code LexerSignal} instance.
     * The class is responsible for determining signal names based on input symbols in a lexer.
     */
    public LexerSignal() {}
    /**
     * Gets the signal name associated with the provided input symbol.
     *
     * @param symbol The input symbol to determine the signal name.
     * @return The signal name corresponding to the input symbol.
     */
    public String getSignalName(final char symbol) {
        String signal;
        if (Character.isLetter(symbol)) {
            signal = "START_WRITE_WORD";
            return signal;
        } else if (symbol == '"') {
            signal = "START_WRITE_STRING";
            return signal;
        } else if (symbol == '=') {
            signal = "START_WRITE_EQUAL";
            return signal;
        } else {
            signal = "DEFAULT";
            return signal;
        }
    }
}
