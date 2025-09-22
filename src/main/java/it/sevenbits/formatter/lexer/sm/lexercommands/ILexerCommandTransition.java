package it.sevenbits.formatter.lexer.sm.lexercommands;


import it.sevenbits.formatter.tools.State;
/**
 * Transition class for obtaining the next lexer command based on the current state.
 */
public class ILexerCommandTransition {
    private final ILexerCommandMap commandMap;
    /**
     * Constructs a new ILexerCommandTransition instance.
     */
    public ILexerCommandTransition() {
        this.commandMap = new ILexerCommandMap();
    }    /**
     * Retrieves the next lexer command based on the given state.
     *
     * @param state The current state of the lexer.
     * @return The lexer command associated with the given state.
     */
    public ILexerCommand nextCommand(final State state) {
        return commandMap.getNextCommand(state);
    }
}
