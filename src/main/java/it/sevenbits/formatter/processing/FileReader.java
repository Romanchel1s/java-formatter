package it.sevenbits.formatter.processing;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Provides a way to read characters from a file.
 */
public class FileReader implements  IReader {
    private final BufferedReader reader;

    /**
     * Constructs a new FileReader given the file path.
     *
     * @param filePath the path of the file to be read.
     * @throws IOException if an I/O error occurs while opening the file.
     */
    public FileReader(final String filePath) throws IOException {
        this.reader = new BufferedReader(new InputStreamReader(new FileInputStream(filePath)));
    }

    @Override
    public boolean hasNext() throws IOException {
        return reader.ready();
    }

    @Override
    public char read() throws IOException, IllegalStateException {
        if (!hasNext()) {
            throw new IllegalStateException("No more symbols to read.");
        }
        return (char) reader.read();
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}
