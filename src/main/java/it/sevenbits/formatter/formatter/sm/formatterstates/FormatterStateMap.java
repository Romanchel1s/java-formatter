package it.sevenbits.formatter.formatter.sm.formatterstates;


import it.sevenbits.formatter.tools.Pair;
import it.sevenbits.formatter.tools.State;

import java.util.HashMap;
import java.util.Map;
/**
 * Represents a mapping of states in the code formatter based on signals during the formatting process.
 * Defines transitions between states based on the current state and the signal received from token processing.
 */
public class FormatterStateMap {
    private final State defaultState = new State("DEFAULT_STATE");

    private final Map<Pair<State, String>, State> states;
    /**
     * Initializes the state map with default and write states.
     * Defines state transitions between default and write states based on signals.
     */
    public FormatterStateMap() {
        states = new HashMap<>();
        State writeState = new State("WRITE_STATE");
        State afterWordState = new State("WRITE_AFTER_WORD_STATE");
        State afterOpenParenthesisState = new State("WRITE_AFTER_PARENTHESIS_STATE");

        states.put(new Pair<>(defaultState, "WRITE"), writeState);
        states.put(new Pair<>(defaultState, "WAIT"), defaultState);
        states.put(new Pair<>(defaultState, "WRITE_WORD"), afterWordState);
        states.put(new Pair<>(defaultState, "WRITE_OPEN_PARENTHESIS"), afterOpenParenthesisState);

        states.put(new Pair<>(writeState, "WAIT"), defaultState);
        states.put(new Pair<>(writeState, "WRITE"), writeState);
        states.put(new Pair<>(writeState, "WRITE_WORD"), afterWordState);
        states.put(new Pair<>(writeState, "WRITE_OPEN_PARENTHESIS"), afterOpenParenthesisState);

        states.put(new Pair<>(afterWordState, "WRITE_WORD"), afterWordState);
        states.put(new Pair<>(afterWordState, "WRITE_SQUARE_BRACKET"), afterWordState);
        states.put(new Pair<>(afterWordState, "WRITE"), writeState);
        states.put(new Pair<>(afterWordState, "WAIT"), defaultState);
        states.put(new Pair<>(afterWordState, "WRITE_OPEN_PARENTHESIS"), afterOpenParenthesisState);
        states.put(new Pair<>(afterWordState, "WRITE_CLOSE_PARENTHESIS"), afterWordState);
        states.put(new Pair<>(afterWordState, "WRITE_EQUALS"), afterWordState);

        states.put(new Pair<>(afterOpenParenthesisState, "WRITE_CLOSE_PARENTHESIS"), afterWordState);
        states.put(new Pair<>(afterOpenParenthesisState, "WRITE_WORD"), afterWordState);
        states.put(new Pair<>(afterOpenParenthesisState, "WAIT"), defaultState);
        states.put(new Pair<>(afterOpenParenthesisState, "WRITE_STRING"), afterWordState);
    }
    /**
     * Gets the default start state of the formatter.
     *
     * @return The default start state.
     */
    public State getStartState() {
        return new State("WRITE_STATE");
    }
    /**
     * Gets the next state based on the current state and the signal received.
     *
     * @param state  The current state.
     * @param signal The signal received from token processing.
     * @return The next state based on the state transition defined in the map.
     */
    public State getNextState(final State state, final String signal) {
        return states.getOrDefault(new Pair<>(state, signal), defaultState);
    }
}