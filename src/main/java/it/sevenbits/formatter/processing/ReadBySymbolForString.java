package it.sevenbits.formatter.processing;

import java.io.IOException;

/**
 * Посимвольное чтение из строки
 */
public class ReadBySymbolForString implements IReader {
    private String input;
    private int position;

    /**
     * Конструктор для ReadBySymbolForString
     * @param input строка, которую нужно прочитать
     */
    public ReadBySymbolForString(final String input) {
        this.input = input;
        this.position = 0;
    }
    @Override
    public char read() throws IOException, IllegalStateException {
        if (!hasNext()) {
            throw new IllegalStateException("No more symbols to read.");
        }
        char currentChar = input.charAt(position);
        position++;
        return currentChar;
    }
    @Override
    public boolean hasNext() {
        return position < input.length();
    }

    @Override
    public void close(){
    }

}
