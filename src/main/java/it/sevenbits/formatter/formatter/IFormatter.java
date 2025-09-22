package it.sevenbits.formatter.formatter;

import it.sevenbits.formatter.processing.IReader;
import it.sevenbits.formatter.processing.IWriter;

import java.io.IOException;
/**
 * Interface representing a formatter for processing source code.
 */
public interface IFormatter {
    /**
     * Formats the source code read from the provided reader and writes the formatted code to the writer.
     *
     * @param reader the reader used for reading the source code.
     * @param writer the writer used for writing the formatted code.
     * @throws IOException if an I/O error occurs while reading or writing the code.
     */
    void format(IReader reader, IWriter writer) throws IOException;
}
