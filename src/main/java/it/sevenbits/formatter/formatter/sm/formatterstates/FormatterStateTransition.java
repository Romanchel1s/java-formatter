package it.sevenbits.formatter.formatter.sm.formatterstates;

import it.sevenbits.formatter.token.IToken;
import it.sevenbits.formatter.tools.State;
/**
 * Manages state transitions in the code formatter based on the current state and the incoming token.
 * The class utilizes a FormatterStateMap to define the valid transitions between states and determines
 * the next state based on the provided token and signals obtained from the FormatterSignal class.
 */
public class FormatterStateTransition {
    private final FormatterStateMap stateMap;
    private final FormatterSignal formatterSignal = new FormatterSignal();
    /**
     * Constructs a new FormatterStateTransition instance.
     * Initializes the FormatterStateMap for defining state transitions.
     */
    public FormatterStateTransition() {
        this.stateMap = new FormatterStateMap();
    }
    /**
     * Determines the next state in the code formatter based on the current state and the incoming token.
     *
     * @param state The current state in the code formatter.
     * @param token The incoming token that triggers the state transition.
     * @return The next state in the code formatter.
     */
    public State nextState(final State state, final IToken token) {
        return stateMap.getNextState(state, formatterSignal.getSignalName(token));
    }
    /**
     * Gets the initial/start state of the code formatter.
     *
     * @return The initial/start state.
     */
    public State getStartState() {
        return this.stateMap.getStartState();
    }
}
