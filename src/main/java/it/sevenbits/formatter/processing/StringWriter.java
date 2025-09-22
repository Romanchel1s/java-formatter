package it.sevenbits.formatter.processing;

import java.io.IOException;

/**
 * Посимвольная запись в строку
 */
public class StringWriter implements IWriter {
    private StringBuilder stringBuilder;

    /**
     * Конструктор StringWriter
     */
    public StringWriter() {
        this.stringBuilder = new StringBuilder();
    }
    @Override
    public void write(final char symbol) throws IOException {
        stringBuilder.append(symbol);
    }

    public String getResult() {
        return stringBuilder.toString();
    }

    @Override
    public void close(){}
}
