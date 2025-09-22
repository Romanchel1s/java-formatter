package it.sevenbits.formatter.lexer.sm.lexerstates;

import it.sevenbits.formatter.tools.Pair;
import it.sevenbits.formatter.tools.State;

import java.util.HashMap;
import java.util.Map;
/**
 * The {@code LexerStateMap} class provides a mapping of states and signals for a lexer.
 * It helps determine the next state during lexical analysis based on the current state and input signals.
 */
class LexerStateMap {
    private final State writeSymbolState = new State("WRITE_SYMBOL");

    private final Map<Pair<State, String>, State> states;
    /**
     * Constructs a new {@code LexerStateMap} instance.
     * The class is responsible for defining state transitions in a lexer based on signals.
     */
    LexerStateMap() {
        states = new HashMap<>();
        State writeWordState = new State("WRITE_WORD");
        State writeStringState = new State("WRITE_STRING");
        State writeEqualState = new State("WRITE_EQUAL");

        states.put(new Pair<>(writeSymbolState, "DEFAULT"), writeSymbolState);
        states.put(new Pair<>(writeSymbolState, "START_WRITE_STRING"), writeStringState);
        states.put(new Pair<>(writeSymbolState, "START_WRITE_WORD"), writeWordState);
        states.put(new Pair<>(writeSymbolState, "START_WRITE_EQUAL"), writeEqualState);

        states.put(new Pair<>(writeStringState, "DEFAULT"), writeSymbolState);
        states.put(new Pair<>(writeStringState, "START_WRITE_WORD"), writeWordState);
        states.put(new Pair<>(writeStringState, "START_WRITE_STRING"), writeStringState);
        states.put(new Pair<>(writeStringState, "START_WRITE_EQUAL"), writeEqualState);

        states.put(new Pair<>(writeWordState, "DEFAULT"), writeSymbolState);
        states.put(new Pair<>(writeWordState, "START_WRITE_WORD"), writeWordState);
        states.put(new Pair<>(writeWordState, "START_WRITE_STRING"), writeStringState);
        states.put(new Pair<>(writeWordState, "START_WRITE_EQUAL"), writeEqualState);

        states.put(new Pair<>(writeEqualState, "DEFAULT"), writeSymbolState);
        states.put(new Pair<>(writeEqualState, "START_WRITE_WORD"), writeWordState);
        states.put(new Pair<>(writeEqualState, "START_WRITE_STRING"), writeStringState);
        states.put(new Pair<>(writeEqualState, "START_WRITE_EQUAL"), writeEqualState);
    }
    /**
     * Gets the starting state for the lexer state machine.
     *
     * @return The initial state for the lexer.
     */
    public State getStartState() {
        return writeSymbolState;
    }
    /**
     * Gets the next state based on the current state and the input signal.
     *
     * @param state  The current state in the lexer state machine.
     * @param signal The input signal indicating the type of tokenization or state transition.
     * @return The next state in the lexer state machine.
     */
    public State getNextState(final State state, final String signal) {
        return states.getOrDefault(new Pair<>(state, signal), writeSymbolState);
    }
}
