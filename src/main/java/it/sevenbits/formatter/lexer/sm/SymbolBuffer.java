package it.sevenbits.formatter.lexer.sm;
/**
 * A simple buffer for storing a single character. It is used in the lexer to temporarily hold a symbol for further processing.
 */
public class SymbolBuffer {
    private char symbol;
    private boolean bufferIsEmpty = true;
    /**
     * Constructs an empty SymbolBuffer.
     */
    public SymbolBuffer() {}
    /**
     * Adds a character to the buffer.
     *
     * @param inputSymbol The character to add to the buffer.
     */
    public void addToBuffer(final char inputSymbol) {
        this.symbol = inputSymbol;
        bufferIsEmpty = false;
    }
    /**
     * Retrieves the character from the buffer.
     *
     * @return The character stored in the buffer.
     */
    public char getFromBuffer() {
        bufferIsEmpty = true;
        return symbol;
    }
    /**
     * Checks if the buffer is empty.
     *
     * @return True if the buffer is empty, false otherwise.
     */
    public boolean isEmpty() {
        return bufferIsEmpty;
    }
}
