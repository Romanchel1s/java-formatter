package it.sevenbits.formatter.formatter.sm.formatterstates;

import it.sevenbits.formatter.token.IToken;

import java.util.HashMap;
/**
 * Represents signals for state transitions in the code formatter based on token types.
 * Utilizes a predefined mapping between token types and signals to determine the appropriate signal
 * for a given token during the formatting process.
 */
public class FormatterSignal {
    private static final HashMap<String, String> SIGNAL_MAP = new HashMap<>();    /**
     * Initializes the signal mapping between token types and signals.
     * Defines the expected signals for different token types during the code formatting process.
     */
    public FormatterSignal() {
        SIGNAL_MAP.put("SPACE", "WRITE");
        SIGNAL_MAP.put("NEWLINE_ESCAPE", "WRITE");

        SIGNAL_MAP.put("WORD", "WRITE_WORD");
        SIGNAL_MAP.put("SEMICOLON", "WRITE");
        SIGNAL_MAP.put("OPEN_BRACKET", "WRITE");
        SIGNAL_MAP.put("CLOSE_BRACKET", "WRITE");
        SIGNAL_MAP.put("OPEN_PARENTHESIS", "WRITE_OPEN_PARENTHESIS");
        SIGNAL_MAP.put("CLOSE_PARENTHESIS", "WRITE_CLOSE_PARENTHESIS");
        SIGNAL_MAP.put("EQUALS", "WRITE_EQUALS");
        SIGNAL_MAP.put("OPEN_SQUARE_BRACKET", "WRITE_SQUARE_BRACKET");
        SIGNAL_MAP.put("CLOSE_SQUARE_BRACKET", "WRITE_SQUARE_BRACKET");
        SIGNAL_MAP.put("IF_OPERATOR", "WRITE");
        SIGNAL_MAP.put("STRING", "WRITE_STRING");
    }
    /**
     * Gets the signal associated with a given token during the code formatting process.
     *
     * @param token The token for which the signal is requested.
     * @return The signal associated with the token or "WAIT" if not found.
     */
    public String getSignalName(final IToken token) {
        return SIGNAL_MAP.getOrDefault(token.getName(), "WAIT");
    }
}
