package it.sevenbits.formatter.lexer.sm.lexerstates;


import it.sevenbits.formatter.tools.State;
/**
 * The {@code LexerStateTransition} class is responsible for managing state transitions in a lexer.
 * It utilizes a {@link LexerStateMap} to define state transitions based on input signals provided by a {@link LexerSignal}.
 * The lexer state transition logic is essential for proper tokenization and processing of input symbols.
 */
public final class LexerStateTransition {

    private final LexerStateMap stateMap;
    private final LexerSignal signal = new LexerSignal();
    /**
     * Constructs a new {@code LexerStateTransition} instance.
     * Initializes the state map for managing lexer state transitions.
     */
    public LexerStateTransition() {
        this.stateMap = new LexerStateMap();
    }

    /**
     * Determines the next lexer state based on the current state and the input symbol.
     *
     * @param state  The current lexer state.
     * @param symbol The input symbol triggering the state transition.
     * @return The next lexer state after processing the input symbol.
     */
    public State nextState(final State state, final char symbol) {
        return stateMap.getNextState(state, signal.getSignalName(symbol));
    }

    public State getStartState() {
        return this.stateMap.getStartState();
    }
}
