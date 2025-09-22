package it.sevenbits.formatter.lexer.sm.lexercommands;


import it.sevenbits.formatter.tools.State;

import java.util.HashMap;
import java.util.Map;
/**
 * Map that associates lexer states with corresponding lexer commands.
 */
public class ILexerCommandMap {
    private final State writeSymbolState = new State("WRITE_SYMBOL");
    private final State writeWordState = new State("WRITE_WORD");
    private final State writeStringState = new State("WRITE_STRING");
    private final State writeEqualState = new State("WRITE_EQUAL");
    private final Map<State, ILexerCommand> commands;
    /**
     * Initializes the lexer command map with default commands for each state.
     */
    ILexerCommandMap() {
        commands = new HashMap<>();

        commands.put(writeSymbolState, new WriteSymbolLexerCommand());
        commands.put(writeWordState, new WriteWordLexerCommand());
        commands.put(writeStringState, new WriteStringLexerCommand());
        commands.put(writeEqualState, new WriteEqualsLexerCommand());

    }
    /**
     * Gets the lexer command associated with the given lexer state.
     *
     * @param state The lexer state for which to get the associated lexer command.
     * @return The lexer command associated with the given state, or a default command if not found.
     */
    public ILexerCommand getNextCommand(final State state) {
        return commands.getOrDefault(state, new WriteSymbolLexerCommand());
    }
}
