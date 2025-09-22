package it.sevenbits.formatter.token;

import java.util.HashMap;

/**
 * Class representing a mapping of character lexemes to token names.
 * Provides a method to retrieve the name associated with a given character.
 */
public class TokenNames {
    private static final HashMap<String, String> NAMES_MAP = new HashMap<>();
    static {
        NAMES_MAP.put(";", "SEMICOLON");
        NAMES_MAP.put("{", "OPEN_BRACKET");
        NAMES_MAP.put("}", "CLOSE_BRACKET");
        NAMES_MAP.put(" ", "SPACE");
        NAMES_MAP.put("\n", "NEWLINE_ESCAPE");
        NAMES_MAP.put("(", "OPEN_PARENTHESIS");
        NAMES_MAP.put(")", "CLOSE_PARENTHESIS");
        NAMES_MAP.put("=", "EQUALS");
        NAMES_MAP.put("==", "DOUBLE_EQUALS");
        NAMES_MAP.put("[", "OPEN_SQUARE_BRACKET");
        NAMES_MAP.put("]", "CLOSE_SQUARE_BRACKET");
        NAMES_MAP.put("if", "IF_OPERATOR");
    }
    /**
     * Gets the name associated with the specified character lexeme.
     *
     * @param lexeme the character lexeme.
     * @return the name associated with the character lexeme, or null if not found.
     */
    public String getName(final String lexeme) {
        if (";{} \n ()[]=".indexOf(lexeme) != -1) {
            String name = NAMES_MAP.get(lexeme);
            return name;
        } else if (lexeme.charAt(0) ==  '"') {
            String name = "STRING";
            return name;
        } else if (Character.isLetter(lexeme.charAt(0))) {
            String name = NAMES_MAP.getOrDefault(lexeme, "WORD");
            return  name;
        } else {
            String name = "UNKNOWN";
            return name;
        }
    }
}
