package it.sevenbits.formatter.formatter.sm.formatterstates;
/**
 * Represents the memory used by the code formatter to track certain state information during the formatting process.
 * The class stores information such as the current bracket counter, a flag indicating the presence of words in the code,
 * and a flag indicating whether the previous token was a word. These values are used to make formatting decisions
 * based on the context of the code being formatted.
 */
public class FormatterMemory {
    private int bracketCounter = 0;
    /**
     * Constructs a new FormatterMemory instance.
     */
    public FormatterMemory(){}
    /**
     * Gets the current bracket counter.
     *
     * @return The current bracket counter.
     */
    public int getBracketCounter() {
        return bracketCounter;
    }
    /**
     * Increments the bracket counter.
     */
    public void plusBracketCounter() {
        bracketCounter++;
    }
    /**
     * Decrements the bracket counter.
     */
    public void minusBracketCounter() {
        bracketCounter--;
    }
}
