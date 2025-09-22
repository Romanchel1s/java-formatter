package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.token.IToken;
import it.sevenbits.formatter.tools.State;
/**
 * Class for handling transitions between formatter commands based on the current state and token.
 */
public class FormatterCommandTransition {
    private final FormatterCommandMap commandMap;
    /**
     * Constructs a new FormatterCommandTransition.
     */
    public FormatterCommandTransition() {
        this.commandMap = new FormatterCommandMap();
    }
    /**
     * Retrieves the next formatter command based on the current state and token.
     *
     * @param state The current state of the formatter.
     * @param token The current token being processed.
     * @return The next formatter command.
     */
    public IFormatterCommand nextCommand(final State state, final IToken token) {
        return commandMap.getNextCommand(state, token.getName());
    }
}
