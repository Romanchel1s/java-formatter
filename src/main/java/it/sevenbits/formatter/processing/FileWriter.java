package it.sevenbits.formatter.processing;


import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;

/**
 * Provides a way to write characters to a file.
 */
public class FileWriter implements IWriter {
    private final BufferedWriter writer;
    /**
     * Constructs a new FileWriter given the file path.
     *
     * @param filePath the path of the file to which characters will be written.
     * @throws IOException if an I/O error occurs while opening or creating the file.
     */
    public FileWriter(final String filePath) throws IOException {
        this.writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filePath)));
    }

    @Override
    public void write(final char symbol) throws IOException {
        writer.write(symbol);
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}
