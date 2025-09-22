package it.sevenbits.formatter.tools;

import java.util.Objects;
/**
 * Represents a state in a state-based system.
 */
public class State {
    private final String currentState;
    /**
     * Constructs a new State.
     *
     * @param currentState The string representation of the current state.
     */
    public State(final String currentState) {
        this.currentState = currentState;
    }
    /**
     * Returns the string representation of the current state.
     * @return string representation of the current state.
     */
    public String toString() {
        return currentState;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        State state = (State) o;
        return Objects.equals(currentState, state.currentState);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currentState);
    }
}